package Bl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona implements Operacion {
    private int idCliente;

    public Cliente() {
    }

    public Cliente(int idCliente, String nombre, String apellido, String carnet, boolean borrado) {
        super(nombre, apellido, carnet, borrado);
        this.idCliente = idCliente;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    @Override
    public List<Cliente> listar() {
        List<Cliente> clientes = new ArrayList<>();
        Connection conexion = Conectar.abrirConexion();
        if (conexion != null) {
            try {
                String query = "SELECT " +
                        "Clientes.idCLiente, " +
                        "Clientes.nombre, " +
                        "Clientes.apellido, " +
                        "Clientes.carnet, " +
                        "Clientes.borrado " +
                        "FROM " +
                        "Clientes " +
                        "WHERE " +
                        "Clientes.borrado = false";

                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(query);

                while (rs.next()) {
                    Cliente cliente = new Cliente(
                            rs.getInt("idCliente"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("carnet"),
                            false // Se asume que borrado es siempre falso
                    );
                    clientes.add(cliente);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                Conectar.cerrarConexion(conexion);
            }
        }
        return clientes;
    }
    
    public static List<Cliente> listarEstatico() {
        return new Cliente().listar();
    }

    public int añadir() {
        Connection conexion = Conectar.abrirConexion();
        
        if (conexion != null) {
            try {
                // Verificar si el carnet ya existe en la base de datos para clientes
                if (existeCarnet(this.getCarnet(), conexion)) {
                    // El carnet ya existe para un cliente, no se puede agregar
                    return -1;
                }
                
                // Obtener la fecha actual
                Date fechaActual = new Date(System.currentTimeMillis());
                
                // Consulta SQL para insertar un nuevo cliente
                String query = "INSERT INTO Clientes (nombre, apellido, carnet, borrado) " +
                               "VALUES (?, ?, ?, ?)";
                
                // Crear una sentencia preparada para la consulta
                PreparedStatement stmt = conexion.prepareStatement(query);
                
                // Establecer los parámetros de la consulta
                stmt.setString(1, this.getNombre());
                stmt.setString(2, this.getApellido());
                stmt.setString(3, this.getCarnet());
                stmt.setBoolean(4, false);
                
                // Ejecutar la consulta
                int filasAfectadas = stmt.executeUpdate();
                
                if (filasAfectadas > 0) {
                    // La inserción se realizó con éxito
                    return filasAfectadas;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                Conectar.cerrarConexion(conexion);
            }
        }
        
        return 0; // Devolver 0 si no se pudo añadir el cliente o hubo un error en la operación
    }

    private boolean existeCarnet(String carnet, Connection conexion) throws SQLException {
        // Consulta SQL para verificar si el carnet existe en la tabla de clientes
        String query = "SELECT COUNT(*) FROM Clientes WHERE carnet = ? AND borrado = false";
        
        PreparedStatement stmt = conexion.prepareStatement(query);
        stmt.setString(1, carnet);
        
        // Ejecutar la consulta y obtener el resultado
        ResultSet resultSet = stmt.executeQuery();
        
        if (resultSet.next()) {
            int count = resultSet.getInt(1);
            return count > 0; // Si count es mayor que 0, el carnet existe en la tabla de clientes
        }
        
        return false;
    }

    @Override
    public boolean borrar(int idCliente) {
        Connection conexion = Conectar.abrirConexion();
        if (conexion != null) {
            try {
                String query = "UPDATE Clientes SET borrado = true WHERE idCliente = ?";

                PreparedStatement stmt = conexion.prepareStatement(query);
                stmt.setInt(1, idCliente);

                int filasAfectadas = stmt.executeUpdate();

                if (filasAfectadas > 0) {
                    // La actualización se realizó con éxito, al menos una fila se modificó
                    return true;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                Conectar.cerrarConexion(conexion);
            }
        }
        return false; // Devuelve false si no se pudo borrar el cliente o hubo un error en la operación
    }

    @Override
    public String toString() {
        return "Bl.Cliente{" +
                "idCliente=" + idCliente +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", carnet='" + carnet + '\'' +
                ", borrado=" + borrado +
                '}';
    }
}
