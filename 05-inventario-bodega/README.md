# Inventario de bodega

Aplicación local para controlar productos, existencias y movimientos de una bodega pequeña sin base de datos.

## Funcionalidades

- Dashboard con productos, unidades, valor de inventario y alertas de stock bajo.
- CRUD completo con SKU, nombre, categoría, stock, mínimo, costo y ubicación.
- Búsqueda, filtro por categoría, estados de stock y confirmación antes de eliminar.
- Movimientos de entrada y salida que actualizan existencias.
- Datos demo, restauración de demo, toasts y diseño responsive.

## Modelo de datos

Los productos se guardan en `localStorage` bajo la clave `bodega-products`. Cada registro contiene `id`, `sku`, `name`, `category`, `stock`, `minimum`, `cost` y `location`. Los movimientos son una operación de interfaz y actualizan el producto guardado.

## Ejecución

No requiere servidor: abre `public/index.html` en el navegador. Opcionalmente puedes servirlo con:

```bash
php -S localhost:8082 -t public
```

## Limitaciones

Es una aplicación local de demostración. No tiene usuarios, permisos, sincronización, base de datos, exportación ni conexión con lectores de códigos.
