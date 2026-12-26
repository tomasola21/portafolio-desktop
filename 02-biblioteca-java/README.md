# Biblioteca Java

## Objetivo y funciones
Aplicacion local de escritorio para consultar libros, ver disponibilidad y registrar prestamos con lector. Incluye catalogo inicial y base SQLite creada automaticamente.

## Arquitectura
Usa Java 17 y Swing. `model` contiene `Libro` y `Prestamo`; `repository` administra schema, seed y consultas JDBC; `controller` coordina eventos; `view` contiene la ventana MVC. La accion de prestamo usa una transaccion para insertar el prestamo y marcar el libro no disponible.

## Instalacion y comandos
Requiere JDK 17 y Maven. Ejecuta `mvn clean compile` para compilar y `mvn exec:java` para abrir la ventana. La dependencia unica es el driver SQLite JDBC. El archivo `biblioteca.sqlite3` se genera localmente.

## Decisiones y limitaciones
Se eligio Swing por ser parte del JDK y no exigir otro runtime. El alcance es intencionalmente pequeno: no hay devolucion, usuarios, multas, busqueda avanzada ni migraciones. Es una practica personal, no un sistema de cliente.
