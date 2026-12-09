# AdmiCam

Aplicación Android desarrollada con Kotlin y vistas XML. Consume una API REST mediante Retrofit y muestra información de SQL Server a través de la API.

## Configuración

1. Abrir la carpeta `codigoKotlin` en Android Studio y sincronizar Gradle.
2. Iniciar la API `codigoAPI` (carpeta hermana) con conexión a SQL Server y verificar:
   - `http://localhost:5000/api/Diagnostico/conexion`
   - `http://localhost:5000/api/Camiones/listarPlantas`
3. Configurar la URL de la API según el dispositivo:
   - **Emulador Android Studio:** `http://10.0.2.2:5000/`
   - **Celular físico por USB (recomendado):** usar `http://127.0.0.1:5000/` y ejecutar `adb reverse tcp:5000 tcp:5000`
   - **Celular por Wi‑Fi:** usar la IP local del PC (ej. `http://192.168.x.x:5000/`)
   La URL por defecto está en `app/build.gradle.kts` (`BuildConfig.URL_API`, por defecto `http://127.0.0.1:5000/`).
4. Ejecutar la app en el emulador/dispositivo.

## Credenciales de prueba (BD EVALUACION_3)

- **Admin:** usuario `ADMIN` (o `ADMINISTRADOR`) / contraseña `ADMIN`
- **Usuario normal (ejemplo):** usuario `5` / contraseña `JVV` (JORGE VERA, activo)

> La app convierte el usuario a mayúsculas. Para admin envía `NOM_PERSONA=ADMINISTRADOR` al endpoint `validaLogin`.

## Módulos

- Acceso y menú principal.
- Registro y administración de usuarios.
- Registro y estado de conductores y camiones.
- Registro de plantas.
- Registro de salidas y retornos.

## Integración

El endpoint `validaLogin` recibe el campo `NOM_PERSONA`. La pantalla permite ingresar el código `USUARIO` y resuelve el nombre correspondiente antes de enviar la solicitud. Para `ADMIN`, el nombre asociado es `ADMINISTRADOR`.

Los mensajes de error se muestran dentro de la aplicación. La conexión requiere que la API esté iniciada y disponible desde el dispositivo donde se ejecuta Android.
