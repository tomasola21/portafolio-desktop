# Pocket Budget

## Objetivo
Panel local para comprender ingresos, gastos y ahorro personal sin cuentas externas ni sincronizacion.

## Funciones
- Resumen de ingresos, gastos y balance con transacciones demo.
- Categorias y filtro de actividad reciente.
- Alta rapida de un movimiento desde la interfaz.
- Backend Rust/SQLite con comandos `listar_transacciones` y `crear_transaccion` documentados en `src-tauri/src/lib.rs`.

## Arquitectura
React presenta el resumen y maneja el estado de demostracion; Tauri comunica la UI con Rust; SQLite conserva transacciones y categorias. `rusqlite` con feature `bundled` evita instalar un servidor de base de datos.

## Instalacion y comandos
Requiere Node.js, Rust/Cargo y prerrequisitos de Tauri. Ejecuta `npm install`, `npm run dev` para la vista web, `npm run build` para compilar frontend y `npm run tauri dev` para la aplicacion de escritorio.

## Decisiones y limitaciones
La moneda es una presentacion simple y no sustituye contabilidad. No hay cuentas bancarias, importacion, presupuestos recurrentes, cifrado, autenticacion ni sincronizacion. Es una practica personal, no un producto financiero ni trabajo de cliente.
