package co.edu.sena.bibliotech.principal;

import co.edu.sena.bibliotech.dao.LibroDAO;
import co.edu.sena.bibliotech.modelo.Libro;

import java.sql.SQLException;
import java.util.List;

/**
 * Clase de prueba de las operaciones de insercion, consulta, actualizacion y eliminacion con JDBC.
 */
public class PrincipalBiblioTech {

    public static void main(String[] args) {
        LibroDAO libroDao = new LibroDAO();
        try {
            Libro nuevoLibro = new Libro(
                    "978-958-778-901-2",
                    "Arquitectura Limpia en Proyectos Web",
                    "Alfaomega",
                    2024,
                    "Guia aplicada al diseno modular de software.",
                    1
            );
            libroDao.insertarLibro(nuevoLibro);
            System.out.println("1. Libro insertado correctamente en bibliotech_db.");

            List<Libro> catalogo = libroDao.consultarLibros();
            System.out.println("2. Total libros consultados: " + catalogo.size());
            for (Libro item : catalogo) {
                System.out.println("   " + item);
            }

            if (!catalogo.isEmpty()) {
                Libro primero = catalogo.get(0);
                primero.setEditorial("Alfaomega Edicion Revisada");
                libroDao.actualizarLibro(primero);
                System.out.println("3. Libro actualizado con id: " + primero.getIdLibro());

                libroDao.eliminarLibro(primero.getIdLibro());
                System.out.println("4. Libro de prueba eliminado con id: " + primero.getIdLibro());
            }
        } catch (SQLException ex) {
            System.err.println("Error al ejecutar operaciones JDBC: " + ex.getMessage());
        }
    }
}
