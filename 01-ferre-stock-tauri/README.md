# Ferre Stock Tauri

Proyecto personal de escritorio para controlar el inventario de una ferreteria.
La interfaz React muestra dashboard, productos, movimientos e indicadores. El
backend Tauri expone comandos Rust que preparan una base SQLite local.

## Ejecucion exacta

Requisitos: Node.js 20+, Rust estable, Cargo y los prerrequisitos de Tauri 2.

```bash
npm install
npm run tauri:dev
```

Para revisar solo la interfaz: `npm run dev`. Para compilar el frontend:
`npm run build`.

## SQLite y comandos

La aplicacion crea `ferre-stock.sqlite3` en el directorio de datos de la
aplicacion. El esquema inicial esta en `src-tauri/src/db.rs` y contiene
`productos` y `movimientos`. Los comandos disponibles son:

- `listar_productos`: devuelve productos ordenados por nombre.
- `resumen_stock`: devuelve unidades, valor de costo y productos bajo minimo.
- `registrar_movimiento`: inserta una entrada o salida y actualiza existencias.

En un entorno real convendria agregar migraciones versionadas, validacion de
permisos y copias de seguridad. Este repositorio es una demostracion personal.
