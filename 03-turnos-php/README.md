# Turnos PHP

## Objetivo y funciones
Agenda local para un consultorio pequeno: alta de turnos, listado ordenado por fecha y hora, estado inicial, datos demo y validacion basica del formulario.

## Arquitectura
PHP 8.1+ sin framework. `public/index.php` recibe el POST y renderiza HTML; `src/Database.php` abre PDO SQLite, crea el schema y siembra datos iniciales; `public/styles.css` contiene la presentacion. Las consultas de alta usan parametros preparados.

## Instalacion
Requiere PHP 8.1+ con las extensiones `pdo` y `pdo_sqlite`. Desde esta carpeta ejecuta `php -S localhost:8080 -t public` y abre `http://localhost:8080`. El directorio `var/` y la base se crean automaticamente.

## Alternativa MySQL
Para un despliegue mayor se puede reemplazar el DSN por `mysql:host=localhost;dbname=turnos;charset=utf8mb4`, configurar credenciales mediante variables de entorno y crear una tabla equivalente con `AUTO_INCREMENT`, `DATETIME` y `VARCHAR`. No se incluye una conexion MySQL operativa para mantener el ejercicio local y sin dependencias externas.

## Limitaciones
No hay autenticacion, calendarios recurrentes, edicion, envio de recordatorios ni control de concurrencia. Es una practica personal, no software de un consultorio cliente.
