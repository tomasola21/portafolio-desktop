<?php
final class Database {
    public static function connect(): PDO {
        $dir = dirname(__DIR__) . '/var'; if (!is_dir($dir)) mkdir($dir, 0775, true);
        $pdo = new PDO('sqlite:' . $dir . '/turnos.sqlite3'); $pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
        $pdo->exec("CREATE TABLE IF NOT EXISTS turnos (id INTEGER PRIMARY KEY AUTOINCREMENT, paciente TEXT NOT NULL, fecha TEXT NOT NULL, hora TEXT NOT NULL, motivo TEXT NOT NULL, estado TEXT NOT NULL DEFAULT 'Pendiente')");
        if ((int)$pdo->query('SELECT COUNT(*) FROM turnos')->fetchColumn() === 0) $pdo->exec("INSERT INTO turnos(paciente,fecha,hora,motivo,estado) VALUES ('Ana Torres', date('now','+1 day'), '09:30', 'Control general', 'Confirmado'), ('Luis Perez', date('now','+2 day'), '11:00', 'Consulta inicial', 'Pendiente')");
        return $pdo;
    }
}
