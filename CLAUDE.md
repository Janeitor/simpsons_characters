# Arquitectura del Proyecto: BigSchoolExample

## ⚠️ REGLAS OBLIGATORIAS (Leer antes de trabajar)
1. **SIEMPRE** leer y seguir las reglas definidas en **`rules.md`**.
2. **SIEMPRE** leer y respetar la arquitectura definida en **`ARCHITECTURE.md`**.
   - No realizar cambios sin verificar primero que cumplen con estas normativas.

## Resumen General
BigSchoolExample es una aplicación Android desarrollada en Kotlin utilizando Jetpack Compose para la interfaz de usuario. Sigue una arquitectura MVVM con Clean Architecture simplificada.

## Estructura de Carpetas
- **/app/src/main/java/com/example/bigschoolexample/**: Código fuente principal de la app.
- **/app/src/main/res/**: Recursos (layouts, strings, temas, etc).
- **/app/src/main/AndroidManifest.xml**: Configuración de componentes y permisos.
- **/gradle/** y archivos `.kts`: Configuración de build y dependencias.

## Principales Tecnologías y Librerías
- **Lenguaje:** Kotlin
- **UI:** Jetpack Compose (Material3)
- **Gestión de dependencias:** Gradle con versiones centralizadas en `libs.versions.toml`
- **Compatibilidad:**
  - `minSdk = 26`
  - `targetSdk = 36`
  - `compileSdk = 36`
- **Testing:** JUnit, Espresso, Compose UI Test

## Estructura de la App
- **MainActivity.kt**: Punto de entrada. Usa `ComponentActivity` y configura el tema y el layout principal con Compose.
- **Composable Functions:**
  - `HomeScreen`: Pantalla principal, compuesta por `BoxExample` y `ColumnExample`.
  - `BoxExample`, `ColumnExample`, `Greeting`: Ejemplos de layouts y componentes Compose.
- **Temas y recursos:**
  - Definidos en `/res/values/themes.xml` y `/res/values/strings.xml`.

## Configuración de Build
- **build.gradle.kts (raíz y app):**
  - Plugins: `com.android.application`, `org.jetbrains.kotlin.plugin.compose`
  - Dependencias: Compose, Material3, Activity Compose, Core KTX, Lifecycle, Testing
  - ProGuard: Desactivado para release por defecto
- **libs.versions.toml:** Centraliza versiones de plugins y librerías

## Notas de Arquitectura
- El proyecto está orientado a aprendizaje y pruebas de Jetpack Compose.
- No implementa aún patrones avanzados (MVVM, DI, repositorios, etc), pero es fácilmente extensible.
- La estructura es ideal para escalar a arquitecturas más complejas en el futuro.

---

_Este archivo fue generado automáticamente para documentar la arquitectura básica del proyecto._

