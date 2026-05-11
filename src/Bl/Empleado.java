package Bl;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Empleado extends Persona implements Operacion {
    private int idEmpleado;
    private String usuario;
    private String contraseña;
    private Date creacion;
    private String rol;

    /**
     * Cache for existing usernames (aliases) to avoid redundant database queries during duplicate checks.
     * HashSet is chosen because contains() and add() provide O(1) average time complexity.
     */
    private static java.util.Set<String> usuariosExistentes = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static boolean cacheCargada = false;

    /**
     * Lazily populates the username cache from the database.
     * Loads only active (non-deleted) usernames once to optimize performance.
     * The initial bulk load is the most intensive operation:
     * Time Complexity: Average O(N), Worst O(N) where N is the total number of records in the database.
     */
    private static synchronized void cargarCacheSiEsNecesario() {
        if (!cacheCargada) {
            Connection conexion = Conectar.abrirConexion();
            if (conexion != null) {
                try {
                    String query = "SELECT alias FROM Empleados WHERE borrado = false";
                    Statement stmt = conexion.createStatement();
                    ResultSet rs = stmt.executeQuery(query);
                    while (rs.next()) {
                        usuariosExistentes.add(rs.getString("alias"));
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

    public Empleado() {
    }

    public Empleado(int idEmpleado, String usuario) {
        this.idEmpleado = idEmpleado;
        this.usuario = usuario;
    }

    public Empleado(int idEmpleado, String usuario, String nombre, String apellido, String carnet, String rol, Date creacion, boolean borrado) {
        super(nombre, apellido, carnet, borrado);
        this.idEmpleado = idEmpleado;
        this.usuario = usuario;
        this.creacion = creacion;
        this.rol = rol;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public Date getCreacion() {
        return creacion;
    }

    public void setCreacion(Date creacion) {
        this.creacion = creacion;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public List<Empleado> listar() {
        List<Empleado> empleados = new ArrayList<>();
        Connection conexion = Conectar.abrirConexion();

        if (conexion != null) {
            try {
                String query = "SELECT " +
                        "Empleados.idEmpleados, " +
                        "Empleados.nombre, " +
                        "Empleados.apellido, " +
                        "Empleados.carnet, " +
                        "Empleados.alias, " +
                        "Empleados.rol, " +
                        "Empleados.creacion, " +
                        "Empleados.borrado " +
                        "FROM " +
                        "Empleados " +
                        "WHERE " +
                        "Empleados.borrado = false ";

                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(query);

                while (rs.next()) {
                    Empleado empleado = new Empleado(
                    		rs.getInt("idEmpleados"),
                    	    rs.getString("alias"),
                    	    rs.getString("nombre"),
                    	    rs.getString("apellido"),
                    	    rs.getString("carnet"),
                    	    rs.getString("rol"),
                    	    rs.getDate("creacion"),
                            false
                    );
                    empleados.add(empleado);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                Conectar.cerrarConexion(conexion);
            }
        }
        return empleados;
    }
    
    public static Empleado validarCredenciales(String usuario, String contraseña) throws SQLException {
        Connection conexion = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        Empleado empleado = null;

        try {
            conexion = Conectar.abrirConexion();
            String sql = "SELECT * FROM Empleados WHERE alias = ? AND clave = ? AND borrado = false";
            pst = conexion.prepareStatement(sql);
            pst.setString(1, usuario);
            pst.setString(2, contraseña);
            rs = pst.executeQuery();

            if (rs.next()) {
                empleado = new Empleado();
                empleado.setIdEmpleado(rs.getInt("idEmpleados"));
                empleado.setUsuario(rs.getString("alias"));
                empleado.setRol(rs.getString("Rol"));
            }
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            Conectar.cerrarConexion(conexion);
        }
        return empleado;
    }
    
    public static List<Empleado> listarEstatico() {
        return new Empleado().listar();
    }
    
    public static int mostrarEmpleado() {
        return new Empleado().getIdEmpleado();
    }
    
    public int añadir() {
        // Ensure cache is populated before check
        cargarCacheSiEsNecesario();

        // Use in-memory cache for duplicate check
        // The most intensive operation is the contains() call on the HashSet:
        // Time Complexity: Average O(1), Worst O(N) where N is the number of elements (only if extreme hash collisions occur).
        if (usuariosExistentes.contains(this.getUsuario())) {
            return -1;
        }

        Connection conexion = Conectar.abrirConexion();
        
        if (conexion != null) {
            try {
                // Obtener la fecha actual
                Date fechaActual = new Date(System.currentTimeMillis());
                
                // Consulta SQL para insertar un nuevo empleado
                String query = "INSERT INTO Empleados (nombre, apellido, carnet, alias, clave, rol, creacion, borrado) " +
                               "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                
                PreparedStatement stmt = conexion.prepareStatement(query);
                
                // Establecer los parámetros de la consulta
                stmt.setString(1, this.getNombre());
                stmt.setString(2, this.getApellido());
                stmt.setString(3, this.getCarnet());
                stmt.setString(4, this.getUsuario());
                stmt.setString(5, this.getContraseña());
                stmt.setString(6, this.getRol());
                stmt.setDate(7, fechaActual);
                stmt.setBoolean(8, false);
                
                // Ejecutar la consulta
                int filasAfectadas = stmt.executeUpdate();
                
                if (filasAfectadas > 0) {
                    // Update cache with new username after successful insertion
                    usuariosExistentes.add(this.getUsuario());
                    return filasAfectadas;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                Conectar.cerrarConexion(conexion);
            }
        }
        
        return 0; // Devolver 0 si no se pudo añadir el empleado o hubo un error en la operación
    }

    private boolean existeUsuario(String usuario, Connection conexion) throws SQLException {
        // This method is now bypassed in añadir() in favor of in-memory cache,
        // but kept for backward compatibility if needed, using the cache for performance.
        cargarCacheSiEsNecesario();
        return usuariosExistentes.contains(usuario);
    }



    @Override
    public boolean borrar(int idEmpleado) {
        Connection conexion = Conectar.abrirConexion();
        if (conexion != null) {
            try {
                // To keep the cache accurate, we must find the alias before logical deletion
                String alias = null;
                String selectQuery = "SELECT alias FROM Empleados WHERE idEmpleados = ?";
                PreparedStatement selectStmt = conexion.prepareStatement(selectQuery);
                selectStmt.setInt(1, idEmpleado);
                ResultSet rs = selectStmt.executeQuery();
                if (rs.next()) {
                    alias = rs.getString("alias");
                }

                String query = "UPDATE Empleados SET borrado = true WHERE idEmpleados = ? AND borrado = false";

                PreparedStatement stmt = conexion.prepareStatement(query);
                stmt.setInt(1, idEmpleado);

                int filasAfectadas = stmt.executeUpdate();

                if (filasAfectadas > 0) {
                    // Remove identifier from cache after successful logical deletion
                    if (alias != null) {
                        usuariosExistentes.remove(alias);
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
        return "Bl.Empleado{" +
                "idEmpleado=" + idEmpleado +
                ", usuario='" + usuario + '\'' +
                ", creacion=" + creacion +
                ", rol='" + rol + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", carnet='" + carnet + '\'' +
                ", borrado=" + borrado +
                '}';
    }
}
