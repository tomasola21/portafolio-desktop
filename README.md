# Portafolio desktop y local

La portada visual del portafolio está disponible en `index.html`, con estilos en
`styles.css` e imágenes referenciales en `assets/`. Puede publicarse directamente
con GitHub Pages porque no requiere compilación.

Cinco proyectos personales de práctica y demostración sobre software local. No son trabajos de clientes, productos comerciales ni evidencia de experiencia profesional: cada carpeta es un ejercicio autocontenido para explorar una arquitectura y un dominio diferente.

| Proyecto | Problema | Stack | Que demuestra |
|---|---|---|---|
| `01-focusdesk-tauri` | Organizar tareas y proyectos personales sin depender de un servidor | TypeScript, React, Tauri, Rust, SQLite | UI por vistas, filtros, estado y comando nativo |
| `02-biblioteca-java` | Gestionar catalogo y prestamos de una biblioteca pequena | Java 17, Swing, MVC, Maven, SQLite | CRUD local, separacion MVC y eventos de escritorio |
| `03-turnos-php` | Registrar y consultar turnos de un consultorio pequeno | PHP 8.1+, PDO SQLite, HTML/CSS | Formulario, validacion, persistencia y estados sin framework |
| `04-farmacia-web` | Explorar el catalogo y la experiencia visual de una farmacia | PHP, HTML, CSS, JavaScript vanilla | Catalogo, filtros, carrito, favoritos y modales locales |
| `05-inventario-bodega` | Controlar existencias de una bodega pequena | HTML, CSS, JavaScript vanilla, localStorage | CRUD, movimientos, alertas y persistencia en el navegador |

## Como ejecutar

Cada README contiene los prerrequisitos y comandos exactos. En resumen, los proyectos Tauri requieren Node.js, Rust y las dependencias de escritorio de Tauri; Java requiere JDK 17 y Maven; PHP requiere PHP 8.1+; los proyectos web no requieren dependencias externas. Las bases se crean en tiempo de ejecucion y no se versionan.

## Alcance honesto

Son demostraciones educativas sin autenticacion, sincronizacion, copias de seguridad, facturacion, despliegue ni garantias de uso real. Los datos incluidos son ficticios y no representan clientes.
