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
        Connection conexion = Conectar.abrirConexion();
        
        if (conexion != null) {
            try {
                // Verificar si el nombre de usuario ya existe en la base de datos
                if (existeUsuario(this.getUsuario(), conexion)) {
                    // El nombre de usuario ya existe, no se puede agregar
                    return -1;
                }
                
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
                    // La inserción se realizó con éxito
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
        // Consulta SQL para verificar si el usuario existe
        String query = "SELECT COUNT(*) FROM Empleados WHERE alias = ?";
        
        // Crear una sentencia preparada para la consulta
        PreparedStatement stmt = conexion.prepareStatement(query);
        stmt.setString(1, usuario);
        
        // Ejecutar la consulta y obtener el resultado
        ResultSet resultSet = stmt.executeQuery();
        
        if (resultSet.next()) {
            int count = resultSet.getInt(1);
            return count > 0; // Si count es mayor que 0, el usuario existe
        }
        
        return false;
    }



    @Override
    public boolean borrar(int idEmpleado) {
        Connection conexion = Conectar.abrirConexion();
        if (conexion != null) {
            try {
                String query = "UPDATE Empleados SET borrado = true WHERE idEmpleados = ? AND borrado = false";

                PreparedStatement stmt = conexion.prepareStatement(query);
                stmt.setInt(1, idEmpleado);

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
