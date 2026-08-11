# BigSchoolExample - The Simpsons App 🍩

Una aplicación Android moderna y temática que permite explorar el universo de personajes de Los Simpson. El proyecto está diseñado siguiendo las mejores prácticas de desarrollo móvil, con una arquitectura robusta y una interfaz de usuario fluida y divertida.

## 🚀 Características

- **Catálogo Completo**: Listado de personajes con nombre, ocupación e imagen.
- **Paginación Infinita**: Carga dinámica de registros a medida que el usuario se desplaza por la lista.
- **Búsqueda en Tiempo Real**: Filtrado de personajes por nombre con actualización instantánea.
- **Filtros por Género**: Clasificación rápida mediante Chips (Todos, Mujeres, Hombres) utilizando tipos enumerados seguros.
- **Interacción Dinámica**: Al pulsar sobre cualquier personaje, se muestra una de sus frases icónicas de forma aleatoria mediante un Toast.
- **Gestión de Errores con Humor**: Vistas personalizadas para falta de conexión a internet o búsquedas sin resultados, manteniendo el tono sarcástico de la serie.
- **Interfaz Temática**: Diseño adaptado con los colores icónicos de la serie (Celeste cielo y Amarillo Simpson).

## 🛠️ Stack Tecnológico

- **Lenguaje**: [Kotlin](https://kotlinlang.org/) (2.0+)
- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Declarative UI)
- **Arquitectura**: MVVM (Model-View-ViewModel) + Principios de Clean Architecture.
- **Red**: [Retrofit 2](https://square.github.io/retrofit/) & Gson para el consumo de APIs REST.
- **Carga de Imágenes**: [Coil](https://coil-kt.github.io/coil/) (Image loading library for Compose).
- **Gestión de Estado**: StateFlow y MutableStateFlow.
- **Inyección de Dependencias**: Implementación manual/patrón repositorio.
- **Build System**: Gradle Kotlin DSL & Version Catalog (`libs.versions.toml`).

## 🏗️ Arquitectura del Proyecto

La aplicación está dividida en capas para asegurar la escalabilidad y facilidad de mantenimiento:

1.  **Data Layer**: Contiene la implementación de la API (Retrofit), los objetos de transferencia de datos (DTOs) y la implementación de los repositorios. Incluye mappers para transformar datos de red en modelos de dominio.
2.  **Domain Layer**: Define la lógica de negocio pura. Contiene los modelos de datos de la aplicación, las interfaces de los repositorios y los tipos enumerados (Enums) para la seguridad de tipos.
3.  **Presentation Layer**: Gestiona la interfaz de usuario.
    -   **ViewModels**: Mantienen el estado de la UI de forma reactiva.
    -   **UI Components**: Composables modulares y reutilizables (`CharacterCard`, `GenderFilterGroup`, `NoInternetView`, etc.).
    -   **States**: Clases de datos que representan el estado exacto de la pantalla en cada momento.

## 📦 Instalación y Uso

### Requisitos previos
- Android Studio Jellyfish | 2023.3.1 o superior.
- JDK 17 o superior.
- Dispositivo Android con API 24 (Nougat) o superior.

### Pasos para ejecutar
1.  Clonar el repositorio:
    ```bash
    git clone https://github.com/tu-usuario/BigSchoolExample.git
    ```
2.  Abrir el proyecto en **Android Studio**.
3.  Sincronizar el proyecto con los archivos de Gradle.
4.  Ejecutar la aplicación en un emulador o dispositivo físico.

### Generar el APK
Para generar un archivo ejecutable para tu teléfono:
1.  Abre la terminal en Android Studio.
2.  Ejecuta el siguiente comando:
    ```bash
    ./gradlew assembleDebug
    ```
3.  Encontrarás el APK en: `app/build/outputs/apk/debug/app-debug.apk`

---
*Desarrollado con ❤️ y mucho D'oh!*
