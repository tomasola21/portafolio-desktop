# FocusDesk

## Objetivo
Gestor local de tareas y proyectos personales para practicar una interfaz de escritorio pequena, clara y sin servidor.

## Funciones
- Dashboard con indicadores, tabs Dashboard/Tareas/Proyectos y datos demo.
- Filtro por estado y alta de tareas desde la interfaz.
- SQLite local con los comandos Tauri `listar_tareas` y `crear_tarea` documentados en `src-tauri/src/lib.rs`.

## Arquitectura y decisiones
React maneja la interfaz y el estado temporal; Tauri expone comandos Rust; SQLite conserva tareas. La demo conserva datos iniciales en frontend para poder revisar la UI con Vite, y el comando nativo queda listo para persistencia real. Se usa `rusqlite` con SQLite embebido para evitar un servicio adicional.

## Instalacion y comandos
Requiere Node.js, Rust/Cargo y prerrequisitos de Tauri. Dentro de esta carpeta: `npm install`, `npm run dev` (solo web), `npm run build` y `npm run tauri dev` (ventana Tauri).

## Limitaciones
No incluye autenticacion, sincronizacion, calendario, notificaciones ni migraciones versionadas. Es un proyecto personal de practica, no un producto para clientes.
