<?php
declare(strict_types=1);

final class Database
{
    private PDO $pdo;
    public function __construct(string $file)
    {
        $this->pdo = new PDO('sqlite:' . $file, null, null, [PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION, PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC]);
        $schema = file_get_contents(__DIR__ . '/../schema.sql');
        if ($schema === false) { throw new RuntimeException('No se pudo leer el esquema'); }
        $this->pdo->exec($schema);
    }
    public function productos(): array { return $this->pdo->query('SELECT * FROM productos ORDER BY nombre')->fetchAll(); }
    public function crearProducto(string $sku, string $nombre, float $costo, float $precio, int $minimo): void { $s = $this->pdo->prepare('INSERT INTO productos(sku,nombre,costo,precio,minimo) VALUES(?,?,?,?,?)'); $s->execute([$sku,$nombre,$costo,$precio,$minimo]); }
    public function movimiento(int $producto, string $tipo, int $cantidad): void { if ($cantidad < 1 || !in_array($tipo, ['entrada','salida'], true)) throw new InvalidArgumentException('Movimiento invalido'); $this->pdo->beginTransaction(); try { $sign = $tipo === 'entrada' ? 1 : -1; $s = $this->pdo->prepare('UPDATE productos SET stock=stock+? WHERE id=? AND stock+? >= 0'); $s->execute([$sign*$cantidad,$producto,$sign*$cantidad]); if ($s->rowCount() !== 1) throw new RuntimeException('Stock insuficiente'); $s = $this->pdo->prepare('INSERT INTO movimientos(producto_id,tipo,cantidad) VALUES(?,?,?)'); $s->execute([$producto,$tipo,$cantidad]); $this->pdo->commit(); } catch (Throwable $e) { $this->pdo->rollBack(); throw $e; } }
    public function resumen(): array { return $this->pdo->query('SELECT COUNT(*) AS productos, COALESCE(SUM(stock),0) AS unidades, COALESCE(SUM(stock*costo),0) AS valor, COALESCE(SUM(stock<=minimo),0) AS alertas FROM productos')->fetch(); }
}
