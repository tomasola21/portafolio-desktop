package com.portafolio.ferre.model;

import java.time.LocalDateTime;

public record Venta(long id, Producto producto, int cantidad, double total, double ganancia, LocalDateTime fecha) { }
