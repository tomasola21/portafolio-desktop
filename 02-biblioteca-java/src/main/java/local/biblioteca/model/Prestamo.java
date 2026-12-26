package local.biblioteca.model;
public record Prestamo(int id, int libroId, String lector, String fecha, boolean activo) {}
