# Ferre Reportes PHP

Aplicacion web local, personal y sin framework para consultar productos,
registrar movimientos y ver reportes de inventario. Usa PDO con SQLite y crea
datos demo la primera vez.

## Ejecutar exactamente

Requiere PHP 8.1+ con las extensiones `pdo` y `pdo_sqlite` habilitadas.

```bash
php -S localhost:8080 -t public
```

Abrir `http://localhost:8080`. La base se crea como `ferre-reportes.sqlite3`
fuera de `public`; `schema.sql` contiene el esquema y los datos iniciales.

El formulario permite dar de alta productos y registrar entradas/salidas. El
reporte muestra unidades, valor a costo y alertas de minimo. No es un sistema
publicado ni incluye login, CSRF o facturacion fiscal: el objetivo es demostrar
PHP procedural organizado por una clase de base de datos.
