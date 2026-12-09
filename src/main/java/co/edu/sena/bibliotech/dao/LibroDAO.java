package co.edu.sena.bibliotech.dao;

import co.edu.sena.bibliotech.config.ConexionBD;
import co.edu.sena.bibliotech.modelo.Libro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementa las operaciones CRUD sobre la tabla libro usando JDBC.
 */
public class LibroDAO {

    public boolean insertarLibro(Libro libro) throws SQLException {
        String sql = "INSERT INTO libro (isbn, titulo, editorial, anio_publicacion, sinopsis, id_categoria) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, libro.getIsbn());
            sentencia.setString(2, libro.getTitulo());
            sentencia.setString(3, libro.getEditorial());
            sentencia.setInt(4, libro.getAnioPublicacion());
            sentencia.setString(5, libro.getSinopsis());
            sentencia.setInt(6, libro.getIdCategoria());
            return sentencia.executeUpdate() > 0;
        }
    }

    public List<Libro> consultarLibros() throws SQLException {
        String sql = "SELECT id_libro, isbn, titulo, editorial, anio_publicacion, sinopsis, id_categoria FROM libro ORDER BY id_libro DESC";
        List<Libro> listaLibros = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                Libro libro = new Libro();
                libro.setIdLibro(resultado.getInt("id_libro"));
                libro.setIsbn(resultado.getString("isbn"));
                libro.setTitulo(resultado.getString("titulo"));
                libro.setEditorial(resultado.getString("editorial"));
                libro.setAnioPublicacion(resultado.getInt("anio_publicacion"));
                libro.setSinopsis(resultado.getString("sinopsis"));
                libro.setIdCategoria(resultado.getInt("id_categoria"));
                listaLibros.add(libro);
            }
        }
        return listaLibros;
    }

    public boolean actualizarLibro(Libro libro) throws SQLException {
        String sql = "UPDATE libro SET isbn = ?, titulo = ?, editorial = ?, anio_publicacion = ?, sinopsis = ?, id_categoria = ? WHERE id_libro = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, libro.getIsbn());
            sentencia.setString(2, libro.getTitulo());
            sentencia.setString(3, libro.getEditorial());
            sentencia.setInt(4, libro.getAnioPublicacion());
            sentencia.setString(5, libro.getSinopsis());
            sentencia.setInt(6, libro.getIdCategoria());
            sentencia.setInt(7, libro.getIdLibro());
            return sentencia.executeUpdate() > 0;
        }
    }

    public boolean eliminarLibro(int idLibro) throws SQLException {
        String sql = "DELETE FROM libro WHERE id_libro = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idLibro);
            return sentencia.executeUpdate() > 0;
        }
    }
}
