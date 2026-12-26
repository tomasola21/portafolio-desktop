# Ferre Ventas Java

Aplicacion personal de escritorio Swing con una arquitectura MVC pequena. Usa
SQLite para guardar productos y ventas, incluye datos de demostracion y calcula
total y ganancia bruta por venta.

## Ejecutar

Requiere JDK 17+ y Maven 3.9+.

```bash
mvn clean compile
mvn exec:java
```

Se crea `ferre-ventas.sqlite3` en el directorio del proyecto. La ventana
permite elegir producto, cantidad y registrar la venta; la tabla inferior
actualiza total vendido y ganancia estimada. El catalogo inicial contiene
tornillos, pintura y una llave ajustable.

## Estructura

`model` contiene `Producto` y `Venta`; `repository` encapsula JDBC y esquema;
`controller` coordina validacion y persistencia; `view` contiene la ventana
Swing. Es una demostracion sin autenticacion ni facturacion fiscal.
