package Bl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conectar {
    private static final String usuario = "root";
    private static final String clave = "1234";
    private static final String host = "localhost";
    private static final int puerto = 2205;
    private static final String nombre = "pos";

    public static Connection abrirConexion() {
        try {
            String servidor = "jdbc:mysql://" + host + ":" + puerto + "/" + nombre;
            return DriverManager.getConnection(servidor, usuario, clave);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

