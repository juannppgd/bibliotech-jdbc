package co.edu.sena.bibliotech.modelo;

/**
 * Entidad que representa un registro de la tabla libro en BiblioTech.
 */
public class Libro {

    private int idLibro;
    private String isbn;
    private String titulo;
    private String editorial;
    private int anioPublicacion;
    private String sinopsis;
    private int idCategoria;

    public Libro() {
    }

    public Libro(String isbn, String titulo, String editorial, int anioPublicacion, String sinopsis, int idCategoria) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.editorial = editorial;
        this.anioPublicacion = anioPublicacion;
        this.sinopsis = sinopsis;
        this.idCategoria = idCategoria;
    }

    public int getIdLibro() { return idLibro; }
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public int getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(int anioPublicacion) { this.anioPublicacion = anioPublicacion; }
    public String getSinopsis() { return sinopsis; }
    public void setSinopsis(String sinopsis) { this.sinopsis = sinopsis; }
    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    @Override
    public String toString() {
        return "Libro{id=" + idLibro + ", isbn='" + isbn + "', titulo='" + titulo
                + "', editorial='" + editorial + "', anio=" + anioPublicacion + "}";
    }
}
