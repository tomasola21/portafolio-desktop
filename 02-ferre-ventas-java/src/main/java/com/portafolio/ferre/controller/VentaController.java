package com.portafolio.ferre.controller;

import com.portafolio.ferre.model.*;
import com.portafolio.ferre.repository.Database;
import java.sql.SQLException;
import java.util.List;

public class VentaController {
    private final Database database;
    public VentaController(Database database) { this.database = database; }
    public List<Producto> productos() throws SQLException { return database.productos(); }
    public List<Venta> ventas() throws SQLException { return database.ventas(); }
    public void vender(Producto producto, int cantidad) throws SQLException { database.guardarVenta(producto, cantidad); }
}
