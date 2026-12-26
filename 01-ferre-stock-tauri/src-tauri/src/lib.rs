mod db;
use serde::Serialize;

#[derive(Serialize)]
struct Product { id: i64, sku: String, nombre: String, stock: i64, minimo: i64, costo: f64 }

#[tauri::command]
fn listar_productos() -> Result<Vec<Product>, String> {
    let conn = db::open("ferre-stock.sqlite3").map_err(|e| e.to_string())?;
    let mut statement = conn.prepare("SELECT id, sku, nombre, stock, minimo, costo FROM productos ORDER BY nombre").map_err(|e| e.to_string())?;
    let rows = statement.query_map([], |row| Ok(Product { id: row.get(0)?, sku: row.get(1)?, nombre: row.get(2)?, stock: row.get(3)?, minimo: row.get(4)?, costo: row.get(5)? })).map_err(|e| e.to_string())?;
    rows.collect::<Result<Vec<_>, _>>().map_err(|e| e.to_string())
}

#[tauri::command]
fn resumen_stock() -> Result<(i64, f64, i64), String> { let conn = db::open("ferre-stock.sqlite3").map_err(|e| e.to_string())?; conn.query_row("SELECT COALESCE(SUM(stock),0), COALESCE(SUM(stock*costo),0), COALESCE(SUM(stock<=minimo),0) FROM productos", [], |r| Ok((r.get(0)?, r.get(1)?, r.get(2)?))).map_err(|e| e.to_string()) }

#[tauri::command]
fn registrar_movimiento(producto_id: i64, tipo: String, cantidad: i64) -> Result<(), String> { let conn = db::open("ferre-stock.sqlite3").map_err(|e| e.to_string())?; let sign = if tipo == "entrada" { 1 } else { -1 }; conn.execute("UPDATE productos SET stock = stock + ?1 WHERE id = ?2", (sign * cantidad, producto_id)).map_err(|e| e.to_string())?; conn.execute("INSERT INTO movimientos (producto_id, tipo, cantidad) VALUES (?1, ?2, ?3)", (producto_id, tipo, cantidad)).map_err(|e| e.to_string())?; Ok(()) }

#[cfg_attr(mobile, tauri::mobile_entry_point)]
pub fn run() { tauri::Builder::default().invoke_handler(tauri::generate_handler![listar_productos, resumen_stock, registrar_movimiento]).run(tauri::generate_context!()).expect("error al ejecutar Tauri"); }
