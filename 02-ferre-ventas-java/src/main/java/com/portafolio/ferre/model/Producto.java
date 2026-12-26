package com.portafolio.ferre.model;

public record Producto(long id, String sku, String nombre, double precio, double costo, int stock) {
    @Override public String toString() { return sku + " - " + nombre + " ($" + String.format("%.2f", precio) + ")"; }
}
