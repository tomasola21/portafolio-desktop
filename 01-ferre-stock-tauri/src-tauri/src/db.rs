use rusqlite::{Connection, Result};

pub fn open(path: &str) -> Result<Connection> {
    let connection = Connection::open(path)?;
    connection.execute_batch("CREATE TABLE IF NOT EXISTS productos (id INTEGER PRIMARY KEY, sku TEXT UNIQUE NOT NULL, nombre TEXT NOT NULL, stock INTEGER NOT NULL DEFAULT 0, minimo INTEGER NOT NULL DEFAULT 0, costo REAL NOT NULL); CREATE TABLE IF NOT EXISTS movimientos (id INTEGER PRIMARY KEY, producto_id INTEGER NOT NULL, tipo TEXT NOT NULL, cantidad INTEGER NOT NULL, creado_en TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP);")?;
    Ok(connection)
}
