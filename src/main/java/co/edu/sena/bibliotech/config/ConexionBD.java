package co.edu.sena.bibliotech.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexion JDBC hacia la base de datos MySQL bibliotech_db.
 */
public class ConexionBD {

    public static final String URL_BD = "jdbc:mysql://localhost:3306/bibliotech_db?useSSL=false&serverTimezone=America/Bogota";
    public static final String USUARIO_BD = "root";
    public static final String CLAVE_BD = "";

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL_BD, USUARIO_BD, CLAVE_BD);
    }
}
