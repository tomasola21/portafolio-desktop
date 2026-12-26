# Portafolio desktop para ferreteria

Portafolio personal de cuatro demostraciones honestas para explorar inventario,
ventas, reportes y compras en una ferreteria. No son trabajos para clientes ni
productos puestos en produccion: son ejercicios practicos, documentados y
reproducibles.

| Proyecto | Tecnologia | Enfoque | Estado |
|---|---|---|---|
| `01-ferre-stock-tauri` | TypeScript, React, Tauri, SQLite | Stock, movimientos e indicadores | Prototipo funcional de interfaz y comandos |
| `02-ferre-ventas-java` | Java Swing, Maven, SQLite | Ventas y margen | Aplicacion compilable y funcional |
| `03-ferre-reportes-php` | PHP, PDO SQLite, HTML/CSS | CRUD y reportes web locales | Aplicacion web sin framework |
| `04-ferre-compras-tauri` | TypeScript, React, Tauri, SQLite | Compras, proveedores y alertas | Prototipo estructural |

## Como ejecutar

Cada README contiene los comandos exactos y los prerrequisitos del proyecto.
Como resumen:

1. Tauri: instalar Node.js, Rust, Cargo y los prerrequisitos de Tauri; ejecutar `npm install` y `npm run tauri dev` dentro del proyecto.
2. Java: instalar JDK 17+ y Maven; ejecutar `mvn clean compile` y `mvn exec:java` dentro de `02-ferre-ventas-java`.
3. PHP: instalar PHP 8.1+ con `pdo_sqlite`; ejecutar `php -S localhost:8080 -t public` dentro de `03-ferre-reportes-php`.

Los datos de ejemplo se crean automaticamente en una base local o se cargan en
memoria, segun el proyecto. Las bases generadas no forman parte del portafolio.

## Alcance honesto

El foco es demostrar organizacion de codigo, persistencia SQLite, interfaces de
escritorio y reportes basicos. No incluye autenticacion, sincronizacion remota,
facturacion fiscal, despliegue ni garantias de uso comercial.
