package Actividad02;

public class Libro {

	private String isbn, titulo, escritor;
    private int anio, unidades;
    private double precio;

    public Libro(String isbn, String titulo, String escritor,
                 int anio, int unidades, double precio) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.escritor = escritor;
        this.anio = anio;
        this.unidades = unidades;
        this.precio = precio;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getEscritor() {
        return escritor;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn
            + ", Título: " + titulo
            + ", Escritor: " + escritor
            + ", Año: " + anio
            + ", Unidades: " + unidades
            + ", Precio: " + precio;
    }
}
