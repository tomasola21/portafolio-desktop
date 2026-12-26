package com.portafolio.ferre.repository;

import com.portafolio.ferre.model.Producto;
import com.portafolio.ferre.model.Venta;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private final String url;
    public Database(String file) { url = "jdbc:sqlite:" + file; }
    private Connection connect() throws SQLException { return DriverManager.getConnection(url); }
    public void init() throws SQLException {
        try (Connection c = connect(); Statement s = c.createStatement()) {
            s.executeUpdate("CREATE TABLE IF NOT EXISTS productos (id INTEGER PRIMARY KEY, sku TEXT UNIQUE, nombre TEXT NOT NULL, precio REAL NOT NULL, costo REAL NOT NULL, stock INTEGER NOT NULL)");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS ventas (id INTEGER PRIMARY KEY, producto_id INTEGER NOT NULL, cantidad INTEGER NOT NULL, total REAL NOT NULL, ganancia REAL NOT NULL, fecha TEXT NOT NULL)");
            try (ResultSet r = s.executeQuery("SELECT COUNT(*) FROM productos")) { if (r.next() && r.getInt(1) == 0) { s.executeUpdate("INSERT INTO productos(sku,nombre,precio,costo,stock) VALUES ('TOR-001','Tornillo 1/4',0.35,0.12,120),('PIN-001','Pintura blanca 1L',12.50,8.50,18),('LLA-001','Llave ajustable',18.90,11.00,9)"); } }
        }
    }
    public List<Producto> productos() throws SQLException { List<Producto> list = new ArrayList<>(); try (Connection c = connect(); PreparedStatement p = c.prepareStatement("SELECT id,sku,nombre,precio,costo,stock FROM productos ORDER BY nombre"); ResultSet r = p.executeQuery()) { while (r.next()) list.add(new Producto(r.getLong(1), r.getString(2), r.getString(3), r.getDouble(4), r.getDouble(5), r.getInt(6))); } return list; }
    public void guardarVenta(Producto p, int cantidad) throws SQLException { if (cantidad < 1 || cantidad > p.stock()) throw new IllegalArgumentException("Cantidad fuera de stock"); try (Connection c = connect()) { c.setAutoCommit(false); try (PreparedStatement v = c.prepareStatement("INSERT INTO ventas(producto_id,cantidad,total,ganancia,fecha) VALUES(?,?,?,?,?)"); PreparedStatement u = c.prepareStatement("UPDATE productos SET stock=stock-? WHERE id=?")) { double total = p.precio() * cantidad; v.setLong(1, p.id()); v.setInt(2, cantidad); v.setDouble(3, total); v.setDouble(4, (p.precio() - p.costo()) * cantidad); v.setString(5, LocalDateTime.now().toString()); v.executeUpdate(); u.setInt(1, cantidad); u.setLong(2, p.id()); u.executeUpdate(); c.commit(); } catch (SQLException e) { c.rollback(); throw e; } } }
    public List<Venta> ventas() throws SQLException { List<Venta> list = new ArrayList<>(); String q = "SELECT v.id,p.id,p.sku,p.nombre,p.precio,p.costo,p.stock,v.cantidad,v.total,v.ganancia,v.fecha FROM ventas v JOIN productos p ON p.id=v.producto_id ORDER BY v.id DESC"; try (Connection c = connect(); PreparedStatement p = c.prepareStatement(q); ResultSet r = p.executeQuery()) { while (r.next()) { Producto prod = new Producto(r.getLong(2),r.getString(3),r.getString(4),r.getDouble(5),r.getDouble(6),r.getInt(7)); list.add(new Venta(r.getLong(1),prod,r.getInt(8),r.getDouble(9),r.getDouble(10),LocalDateTime.parse(r.getString(11)))); } } return list; }
}
