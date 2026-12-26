# Natura Farma

Demo local de una farmacia moderna centrada en cuidado personal, dermocosmetica y bienestar.

## Funciones

- Catalogo renderizado desde PHP con busqueda y filtro por categoria.
- Carrito lateral con cantidades, subtotal y total.
- Favoritos, toasts, menu responsive y modal de inicio de sesion simulado.
- Hero, categorias, beneficios, ofertas y footer responsive.

## Estructura

`public/index.php` contiene el layout y el catalogo; `styles.css` define la interfaz; `app.js` controla toda la interaccion en el navegador.

## Ejecucion

Requiere PHP 8.1 o superior. Desde esta carpeta ejecuta:

```bash
php -S localhost:8081 -t public
```

Luego abre `http://localhost:8081`.

## Alcance

Es una demo visual no transaccional: no procesa pagos, pedidos ni datos reales. El login solo muestra una interfaz simulada y el carrito vive en memoria durante la sesion de la pagina.
