package bugbusters.modelo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/bugbusters_producto3";
    private static final String USUARIO = "bugbusters_user";
    private static final String PASSWORD = "BugBusters1234";
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}