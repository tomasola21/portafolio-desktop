use rusqlite::{Connection, params};
use serde::Serialize;
#[derive(Serialize)] struct Task { id: i64, title: String, project: String, status: String }
fn connection() -> rusqlite::Result<Connection> { let db = Connection::open("focusdesk.sqlite3")?; db.execute_batch("CREATE TABLE IF NOT EXISTS tasks (id INTEGER PRIMARY KEY, title TEXT NOT NULL, project TEXT NOT NULL, status TEXT NOT NULL DEFAULT 'Pendiente');")?; Ok(db) }
/// Devuelve las tareas almacenadas para alimentar la vista de tareas.
#[tauri::command]
fn listar_tareas() -> Result<Vec<Task>, String> { let db = connection().map_err(|e| e.to_string())?; let mut q = db.prepare("SELECT id,title,project,status FROM tasks ORDER BY id DESC").map_err(|e| e.to_string())?; let rows = q.query_map([], |r| Ok(Task { id:r.get(0)?, title:r.get(1)?, project:r.get(2)?, status:r.get(3)? })).map_err(|e| e.to_string())?; rows.collect::<Result<Vec<_>,_>>().map_err(|e| e.to_string()) }
/// Crea una tarea pendiente y devuelve su identificador.
#[tauri::command]
fn crear_tarea(title: String, project: String) -> Result<i64, String> { let db=connection().map_err(|e|e.to_string())?; db.execute("INSERT INTO tasks(title,project) VALUES (?1,?2)",params![title,project]).map_err(|e|e.to_string())?; Ok(db.last_insert_rowid()) }
pub fn run() { tauri::Builder::default().invoke_handler(tauri::generate_handler![listar_tareas, crear_tarea]).run(tauri::generate_context!()).expect("error al iniciar FocusDesk"); }
