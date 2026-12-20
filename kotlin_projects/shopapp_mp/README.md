# shopapp_mp — Expedientes policiales

Proyecto Android (Kotlin + Jetpack Compose + Hilt + Retrofit). Autor: **Hernán Varas**.

- Paquete: `com.varas.shopapp` · applicationId: `com.varas.shopapp.mp`
- Backend: ShopAPI (`API_BASE_URL`, por defecto `http://10.0.2.2:8000/api/`; otra URL en `local.properties`)
- Abrir con Android Studio y usar **Gradle JDK 17 o 21** (no JDK 25).

## Equivalencias de tema (endpoints y DTOs no cambian)
| Código / API | En la app |
|---|---|
| Category | Tipo de caso |
| Product | Expediente |
| price / priceWithTax | Tasa de copia certificada (sin / con IVA 15%) |
| stock | Copias certificadas disponibles |
| Cart | Solicitud de copias |
| Order | Solicitud / trámite |

## Avance
- [x] **M1** Gradle + Version Catalog, design system Material 3, modelos de dominio, Application con Hilt
- [x] **M2** DataStore, DTOs, ApiError, APIs Retrofit, interceptores JWT, módulos Hilt, CategoryRepository
- [x] **M3** AuthRepository, AuthViewModel, Login/Registro, componentes reutilizables
- [x] **M4** NavGraph con guards, BottomNavBar, Home y Catálogo con filtros y paginación
- [x] **M5** Detalle de expediente, solicitud (BottomSheet) con IVA, checkout de 3 pasos
