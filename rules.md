# Reglas de Desarrollo del Proyecto

Este archivo contiene reglas críticas que deben seguirse en todo momento durante el desarrollo.

## Regla de Oro
- **SIEMPRE** lee y revisa el archivo `ARCHITECTURE.md` antes de realizar cualquier cambio, propuesta o generación de código. Esta norma es imperativa y nunca debe saltarse.

## Arquitectura y Estructura
- Respetar la separación de capas: `presentation`, `domain`, `data`, `di`.
- Los componentes de UI (Composables) deben vivir en `presentation/component/` o `presentation/screen/`.
- No mezclar responsabilidades entre capas.

## Desarrollo UI (Jetpack Compose)
- Usar siempre Jetpack Compose para la interfaz.
- Mantener los Composables "puros" (State Hoisting).
- El estado de la UI se gestiona en ViewModels usando `UiState` y `StateFlow`.

## Gestión de Dependencias
- Usar el Version Catalog (`libs.versions.toml`) para todas las dependencias.
- Después de añadir una dependencia, es **OBLIGATORIO** realizar un Gradle Sync.

## Red y Datos
- Verificar siempre la conexión a internet (`NetworkMonitor`) antes de realizar llamadas remotas.
- Capturar errores de red y servidor, transformándolos en `AppResult`.
- Los DTOs nunca deben salir de la capa `data`; usar mappers para convertirlos a modelos de dominio.
