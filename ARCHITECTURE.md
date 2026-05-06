# ARCHITECTURE.md

## Objetivo del documento

Este documento define las reglas de arquitectura y desarrollo que GitHub Copilot debe seguir antes de proponer, modificar o generar código en esta aplicación.

Copilot debe leer y respetar este archivo antes de realizar cualquier cambio.

La prioridad del proyecto es construir un MVP Android rápido, mantenible y con buenas prácticas, evitando sobreingeniería.

---

## Contexto del proyecto

* Tipo de aplicación: Android nativa.
* Lenguaje principal: Kotlin.
* UI: Jetpack Compose.
* Arquitectura: MVVM con Clean Architecture simplificada.
* Proyecto nuevo.
* Objetivo: MVP funcional en poco tiempo.
* No modularizar el proyecto.
* Usar patrones solo cuando aporten claridad o reduzcan duplicación.

---

## Regla principal para Copilot

Antes de escribir o modificar código, Copilot debe comprobar que el cambio respeta:

1. Separación clara de capas.
2. Uso de Jetpack Compose para toda la UI.
3. Uso de ViewModel para estado y lógica de presentación.
4. Uso de casos de uso cuando exista lógica de negocio o coordinación.
5. Uso de repositorios para acceso a datos.
6. Uso de Retrofit para llamadas HTTP.
7. Verificación de conexión a internet antes de cualquier llamada remota.
8. Manejo explícito de errores antes, durante y después de llamadas remotas.
9. Exposición de estados de carga, éxito y error para que la vista pueda representarlos.
10. Simplicidad: no añadir abstracciones innecesarias.

---

## Estructura recomendada del proyecto

No se debe modularizar el proyecto. Toda la app vive dentro del módulo `app`.

Estructura recomendada:

```text
app/src/main/java/com/example/app/
│
├── data/
│   ├── remote/
│   │   ├── api/
│   │   ├── dto/
│   │   └── mapper/
│   ├── repository/
│   └── connectivity/
│
├── domain/
│   ├── model/
│   ├── repository/
│   └── usecase/
│
├── presentation/
│   ├── screen/
│   ├── component/
│   ├── viewmodel/
│   └── state/
│
├── di/
│
└── MainActivity.kt
```

Esta estructura puede adaptarse ligeramente si el proyecto lo necesita, pero Copilot no debe mezclar responsabilidades entre capas.

---

## Capas de la arquitectura

### 1. Presentation

Contiene todo lo relacionado con la interfaz de usuario y el estado visual.

Debe incluir:

* Pantallas Jetpack Compose.
* Componentes Compose reutilizables.
* ViewModels.
* Estados de pantalla.
* Eventos de UI.

Reglas:

* Las pantallas Compose no deben hacer llamadas directas a Retrofit.
* Las pantallas Compose no deben acceder directamente a repositorios.
* Las pantallas Compose observan estado desde el ViewModel.
* El ViewModel expone `UiState` usando `StateFlow` o `MutableStateFlow`.
* La UI debe representar estados de carga, éxito y error.
* La lógica de negocio no debe vivir en Composables.

Ejemplo de estado recomendado:

```kotlin
data class ExampleUiState(
    val isLoading: Boolean = false,
    val data: List<ExampleItem> = emptyList(),
    val errorMessage: String? = null
)
```

---

### 2. Domain

Contiene las reglas de negocio y contratos principales de la app.

Debe incluir:

* Modelos de dominio.
* Interfaces de repositorios.
* Casos de uso.

Reglas:

* La capa `domain` no debe depender de Android.
* La capa `domain` no debe conocer Retrofit, DTOs ni detalles de red.
* Los modelos de dominio deben ser simples y representar datos usados por la app.
* Crear casos de uso cuando haya lógica, validación o coordinación entre repositorios.
* No crear casos de uso vacíos si solo delegan sin aportar claridad.

Ejemplo:

```kotlin
class GetItemsUseCase(
    private val repository: ItemRepository
) {
    suspend operator fun invoke(): Result<List<Item>> {
        return repository.getItems()
    }
}
```

---

### 3. Data

Contiene la implementación del acceso a datos.

Debe incluir:

* Implementaciones de repositorios.
* Servicios Retrofit.
* DTOs.
* Mappers de DTO a modelo de dominio.
* Verificación de conexión a internet.

Reglas:

* Retrofit solo debe usarse en la capa `data`.
* Los DTOs no deben llegar a la capa `presentation`.
* Los DTOs deben mapearse a modelos de dominio.
* Los errores de red deben capturarse y transformarse en resultados controlados.
* Antes de cada llamada HTTP debe comprobarse si hay conexión a internet.
* Si no hay internet, debe devolverse un error controlado.

---

## Llamadas de red

Todas las llamadas a internet deben cumplir esta secuencia:

1. Verificar si hay conexión a internet.
2. Si no hay conexión, devolver un error controlado.
3. Ejecutar la llamada Retrofit.
4. Verificar si la respuesta es correcta.
5. Si la respuesta no es correcta, devolver un error controlado.
6. Mapear DTOs a modelos de dominio.
7. Devolver resultado de éxito.
8. Capturar excepciones y devolver error controlado.

No se deben lanzar excepciones sin controlar hacia la UI.

---

## Resultado de operaciones

Para comunicar éxito o error entre capas, usar un resultado controlado.

Puede usarse `kotlin.Result` o una sealed class propia si aporta claridad.

Recomendación para este MVP:

```kotlin
sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>
    data class Error(val message: String) : AppResult<Nothing>
}
```

Reglas:

* La capa `data` debe devolver errores entendibles.
* El ViewModel debe convertir errores en mensajes representables en la UI.
* La UI no debe interpretar excepciones técnicas.

---

## Manejo de internet y errores

Debe existir una abstracción simple para comprobar conexión:

```kotlin
interface NetworkMonitor {
    fun isConnected(): Boolean
}
```

Uso esperado en repositorios:

```kotlin
class ItemRepositoryImpl(
    private val api: ItemApi,
    private val networkMonitor: NetworkMonitor
) : ItemRepository {

    override suspend fun getItems(): AppResult<List<Item>> {
        if (!networkMonitor.isConnected()) {
            return AppResult.Error("No hay conexión a internet")
        }

        return try {
            val response = api.getItems()

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    AppResult.Success(body.map { it.toDomain() })
                } else {
                    AppResult.Error("La respuesta del servidor está vacía")
                }
            } else {
                AppResult.Error("Error del servidor: ${response.code()}")
            }
        } catch (e: Exception) {
            AppResult.Error("No se pudo completar la petición")
        }
    }
}
```

---

## ViewModels

Los ViewModels deben:

* Recibir casos de uso o repositorios, preferiblemente casos de uso si existe lógica.
* Exponer un único estado observable por pantalla.
* No contener lógica de red directa.
* No conocer Retrofit.
* Gestionar loading, success y error.
* Limpiar errores si la UI lo necesita.

Ejemplo:

```kotlin
class ExampleViewModel(
    private val getItemsUseCase: GetItemsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExampleUiState())
    val uiState = _uiState.asStateFlow()

    fun loadItems() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            when (val result = getItemsUseCase()) {
                is AppResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            data = result.data,
                            errorMessage = null
                        )
                    }
                }

                is AppResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.message
                        )
                    }
                }
            }
        }
    }
}
```

---

## Jetpack Compose

Toda la interfaz debe implementarse con Jetpack Compose.

Reglas:

* No usar XML layouts.
* No poner lógica de negocio en Composables.
* Los Composables deben ser lo más puros posible.
* Las pantallas reciben estado y callbacks.
* Separar pantalla principal y componentes reutilizables.
* Usar `collectAsStateWithLifecycle` para observar estados desde ViewModel.

Ejemplo:

```kotlin
@Composable
fun ExampleScreen(
    viewModel: ExampleViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ExampleContent(
        state = uiState,
        onRetry = viewModel::loadItems
    )
}
```

---

## Retrofit

Reglas:

* Definir interfaces Retrofit en `data/remote/api`.
* Definir DTOs en `data/remote/dto`.
* No usar DTOs fuera de `data`.
* Usar mappers para convertir DTOs a modelos de dominio.
* No llamar Retrofit desde ViewModel ni Composables.

Ejemplo:

```kotlin
interface ItemApi {
    @GET("items")
    suspend fun getItems(): Response<List<ItemDto>>
}
```

---

## Mappers

Los mappers deben estar en `data/remote/mapper` o junto al DTO si el proyecto es muy pequeño.

Ejemplo:

```kotlin
fun ItemDto.toDomain(): Item {
    return Item(
        id = id,
        name = name
    )
}
```

Reglas:

* No mapear datos en Composables.
* No usar DTOs como modelos de UI.
* No devolver DTOs desde repositorios de dominio.

---

## Inyección de dependencias

Para un MVP rápido, usar una solución simple.

Opciones aceptadas:

* Hilt, si ya está configurado.
* Un contenedor manual simple, si se quiere avanzar rápido.

Reglas:

* No instanciar Retrofit directamente dentro de ViewModels.
* No instanciar repositorios directamente dentro de Composables.
* Centralizar creación de dependencias.
* Evitar frameworks o configuraciones innecesarias si retrasan el MVP.

---

## Patrones permitidos

Usar solo patrones necesarios:

* MVVM.
* Repository Pattern.
* Use Case cuando aporte claridad.
* Mapper DTO → Domain.
* UiState.
* AppResult o Result controlado.

Evitar:

* Modularización prematura.
* Abstracciones genéricas innecesarias.
* Capas vacías.
* Managers globales sin responsabilidad clara.
* Herencias complejas.
* Overengineering.

---

## Reglas de nombres

Recomendaciones:

* ViewModel: `FeatureViewModel`.
* Pantalla: `FeatureScreen`.
* Estado: `FeatureUiState`.
* Repositorio de dominio: `FeatureRepository`.
* Implementación data: `FeatureRepositoryImpl`.
* Caso de uso: `GetFeatureUseCase`, `CreateFeatureUseCase`, etc.
* DTO: `FeatureDto`.
* Mapper: `toDomain()`.

---

## Testing

Como es un MVP rápido, no bloquear el desarrollo con exceso de tests.

Prioridad:

1. Tests de casos de uso si contienen lógica.
2. Tests de ViewModel si hay estados importantes.
3. Tests de repositorio si hay manejo de errores relevante.

No crear tests triviales que no aporten valor.

---

## Qué debe evitar Copilot

Copilot no debe:

* Crear módulos nuevos.
* Usar XML para UI.
* Poner lógica de negocio en Composables.
* Llamar Retrofit desde ViewModels o Composables.
* Exponer DTOs fuera de la capa `data`.
* Ignorar errores de red.
* Hacer llamadas HTTP sin comprobar conexión.
* Lanzar excepciones sin capturarlas en repositorios.
* Crear abstracciones complejas para un MVP corto.
* Añadir librerías sin necesidad clara.
* Mezclar responsabilidades entre capas.

---

## Checklist antes de modificar código

Antes de hacer un cambio, Copilot debe verificar:

* ¿El cambio pertenece a la capa correcta?
* ¿La UI está hecha con Compose?
* ¿La pantalla solo consume estado y emite eventos?
* ¿El ViewModel expone un `UiState` claro?
* ¿La llamada de red pasa por repositorio?
* ¿Se comprueba conexión antes de llamar a internet?
* ¿Se capturan errores de red y servidor?
* ¿La UI puede mostrar loading, éxito y error?
* ¿Hay DTOs filtrándose fuera de `data`?
* ¿La solución es simple y adecuada para un MVP?

---

## Prioridad de decisiones

Cuando haya dudas, Copilot debe priorizar en este orden:

1. Que funcione correctamente.
2. Que respete la separación de capas.
3. Que los errores se puedan representar en UI.
4. Que sea simple de entender.
5. Que no añada sobreingeniería.
6. Que sea fácil de modificar después.

---

## Instrucción final para Copilot

Antes de generar código, Copilot debe pensar:

> ¿Este cambio mantiene MVVM + Clean Architecture simplificada, usa Compose, mantiene las capas separadas, controla internet y errores, y evita sobreingeniería?

Si la respuesta es no, Copilot debe ajustar la solución antes de escribir código.
