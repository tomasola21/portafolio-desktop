# Ferre Compras Tauri

Prototipo personal de escritorio para planificar compras de una ferreteria.
Organiza proveedores, ordenes de compra y alertas generadas a partir del stock
minimo. La interfaz React ya permite revisar el flujo; los comandos Rust dejan
documentado el limite de persistencia que se implementaria en SQLite.

## Ejecucion exacta

Con Node.js 20+, Rust estable, Cargo y prerrequisitos de Tauri 2:

```bash
npm install
npm run tauri:dev
```

Solo frontend: `npm run dev`. Build: `npm run build`.

## Modelo SQLite y comandos previstos

`src-tauri/src/db.rs` crea `proveedores`, `ordenes_compra` y
`ordenes_compra_detalle`. `listar_alertas` calcula faltantes; `listar_proveedores`
devuelve el catalogo; `crear_orden` valida proveedor y cantidades antes de
guardar. La base local se ubicaria en `ferre-compras.sqlite3`.

Es un prototipo estructural: no simula que exista un flujo de compras completo,
ni incluye recepcion parcial, autenticacion o integracion con proveedores.
