# admin-camiones-kotlin-api

Proyecto de administración de camiones (app Android Kotlin + API C# .NET).

## Estructura
- codigoAPI/ : API REST en C# (.NET 8) + SQL Server (EVALUACION_3).
- codigoKotlin/ : App Android en Kotlin (Retrofit) que consume la API.

## Ejecucion rapida
1. API: cd codigoAPI; dotnet run --launch-profile http (http://localhost:5000)
2. Android: abrir codigoKotlin en Android Studio. URL por defecto http://127.0.0.1:5000/ (adb reverse tcp:5000 tcp:5000 para USB).

## Credenciales de prueba
- Admin: usuario ADMIN / contrasena ADMIN
- Usuario normal: usuario 5 / contrasena JVV
