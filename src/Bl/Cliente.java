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

    /**
    * Caché de carnets existentes para evitar consultas redundantes a la base de datos durante verificaciones de duplicados.
    * Se usa HashSet porque contains() y add() son O(1) en promedio, evitando latencia de red y sobrecarga de BD.
    */
    private static java.util.Set<String> carnetsExistentes = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static boolean cacheCargada = false;

    /**
     * Carga perezosamente la caché de carnets desde la base de datos.
     * Carga solo carnets activos (no eliminados) para garantizar precisión.
     * La carga masiva es la operación más intensiva durante la inicialización:
     * Complejidad Temporal: Promedio O(N), Peor caso O(N) donde N es el número de registros en la base de datos.
     */
    private static synchronized void cargarCacheSiEsNecesario() {
        if (!cacheCargada) {
            Connection conexion = Conectar.abrirConexion();
            if (conexion != null) {
                try {
                    String query = "SELECT carnet FROM Clientes WHERE borrado = false";
                    Statement stmt = conexion.createStatement();
                    ResultSet rs = stmt.executeQuery(query);
                    while (rs.next()) {
                        carnetsExistentes.add(rs.getString("carnet"));
                    }
                    cacheCargada = true;
                } catch (SQLException e) {
                    e.printStackTrace();
                } finally {
                    Conectar.cerrarConexion(conexion);
                }
            }
        }
    }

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
        // Asegurar que la caché esté cargada antes de verificar
        cargarCacheSiEsNecesario();

        // Usar caché en memoria para verificar duplicados
        // La operación más intensiva es la llamada a contains() en el HashSet:
        // Complejidad Temporal: Promedio O(1), Peor caso O(N) donde N es el número de elementos (solo si ocurren colisiones extremas de hash).
        if (carnetsExistentes.contains(this.getCarnet())) {
            return -1;
        }

        Connection conexion = Conectar.abrirConexion();
        
        if (conexion != null) {
            try {
                // Obtener la fecha actual
                Date fechaActual = new Date(System.currentTimeMillis());
                
                // Consulta SQL para insertar un nuevo cliente
                String query = "INSERT INTO Clientes (nombre, apellido, carnet, borrado) " +
                               "VALUES (?, ?, ?, ?)";
                
                // Crear una sentencia preparada para la consulta
                PreparedStatement stmt = conexion.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
                
                // Establecer los parámetros de la consulta
                stmt.setString(1, this.getNombre());
                stmt.setString(2, this.getApellido());
                stmt.setString(3, this.getCarnet());
                stmt.setBoolean(4, false);
                
                // Ejecutar la consulta
                int filasAfectadas = stmt.executeUpdate();
                
                if (filasAfectadas > 0) {
                    // Actualizar caché con el nuevo identificador después de la inserción exitosa
                    carnetsExistentes.add(this.getCarnet());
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
        // Este método ahora se omite en añadir() en favor de la caché en memoria,
        // pero se mantiene para compatibilidad con versiones anteriores si es necesario, usando la caché por rendimiento.
        cargarCacheSiEsNecesario();
        return carnetsExistentes.contains(carnet);
    }

    @Override
    public boolean borrar(int idCliente) {
        Connection conexion = Conectar.abrirConexion();
        if (conexion != null) {
            try {
                // Para mantener la caché precisa, debemos encontrar el carnet antes de la eliminación lógica
                String carnet = null;
                String selectQuery = "SELECT carnet FROM Clientes WHERE idCliente = ?";
                PreparedStatement selectStmt = conexion.prepareStatement(selectQuery);
                selectStmt.setInt(1, idCliente);
                ResultSet rs = selectStmt.executeQuery();
                if (rs.next()) {
                    carnet = rs.getString("carnet");
                }

                String query = "UPDATE Clientes SET borrado = true WHERE idCliente = ?";

                PreparedStatement stmt = conexion.prepareStatement(query);
                stmt.setInt(1, idCliente);

                int filasAfectadas = stmt.executeUpdate();

                if (filasAfectadas > 0) {
                    // Eliminar identificador de la caché después de la eliminación lógica exitosa
                    if (carnet != null) {
                        carnetsExistentes.remove(carnet);
                    }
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
