package Bl;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Inventario extends Item implements Operacion {
    private int idInventario;
    private String accion;
    private Date fecha;
    private String modeloProducto;
    private String nombreEmpleado;

    public Inventario() {
    }

    public Inventario(int idInventario, String accion, int cantidad, String descripcion, Date fecha, boolean borrado, String modeloProducto, String nombreEmpleado) {
        super(descripcion, borrado, cantidad);
        this.idInventario = idInventario;
        this.accion = accion;
        this.fecha = fecha;
        this.modeloProducto = modeloProducto;
        this.nombreEmpleado = nombreEmpleado;
    }

    public int getIdInventario() {
        return idInventario;
    }

    public void setIdInventario(int idInventario) {
        this.idInventario = idInventario;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getModeloProducto() {
        return modeloProducto;
    }

    public void setModeloProducto(String modeloProducto) {
        this.modeloProducto = modeloProducto;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    @Override
    public List<Inventario> listar() {
        List<Inventario> inventarios = new ArrayList<>();
        Connection conexion = Conectar.abrirConexion();
        if (conexion != null) {
            try {
                String query = "SELECT " +
                        "InventarioHistorico.idInventarioHistorico, " +
                        "InventarioHistorico.accion, " +
                        "InventarioHistorico.cantidad, " +
                        "InventarioHistorico.descripcion, " +
                        "InventarioHistorico.fecha, " +
                        "InventarioHistorico.borrado, " +
                        "Productos.modelo, " +
                        "Empleados.nombre " +
                        "FROM InventarioHistorico " +
                        "INNER JOIN Productos " +
                        "ON InventarioHistorico.Productos_idProducto = Productos.idProducto " +
                        "INNER JOIN Empleados " +
                        "ON InventarioHistorico.Empleados_idEmpleados = Empleados.idEmpleados " +
                        "WHERE Empleados.borrado = false";

                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(query);

                while (rs.next()) {
                    Inventario inventario = new Inventario(
                            rs.getInt("idInventarioHistorico"),
                            rs.getString("accion"),
                            rs.getInt("cantidad"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha"),
                            false,
                            rs.getString("modelo"),
                            rs.getString("nombre")
                    );
                    inventarios.add(inventario);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                Conectar.cerrarConexion(conexion);
            }
        }


        return inventarios;
    }

    public static int crearInventario(int cantidad) {
        Connection conexion = Conectar.abrirConexion();

        // Define la consulta SQL para insertar un nuevo registro de inventario con la cantidad especificada.
        String sql = "INSERT INTO InventarioExistente (cantidad) VALUES (?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // Prepara la consulta SQL y configura el valor del parámetro de cantidad.
            stmt.setInt(1, cantidad);

            // Ejecuta la consulta SQL para insertar el nuevo registro de inventario.
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                // Recupera las claves generadas (en este caso, el ID del inventario recién creado).
                if (generatedKeys.next()) {
                    // Retorna el ID del inventario recién creado.
                    return generatedKeys.getInt(1);
                } else {
                    // Si no se obtuvo ninguna clave generada, lanza una excepción indicando que la creación del inventario falló.
                    throw new SQLException("Creating inventory failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            // En caso de una excepción SQL, imprime la traza de la excepción y retorna -1 para indicar un error.
            e.printStackTrace();
            return -1;
        }
    }
    
    public static boolean modificarInventario(int idProducto, int nuevaCantidad) {
        Connection conexion = Conectar.abrirConexion();

        // Define la consulta SQL para actualizar la cantidad del inventario existente para un producto específico.
        String sql = "UPDATE InventarioExistente SET cantidad = ? WHERE idInventario = (SELECT InventarioExistente_idInventario FROM Productos WHERE idProducto = ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            // Configura los valores de los parámetros: nuevaCantidad y idProducto.
            stmt.setInt(1, nuevaCantidad);
            stmt.setInt(2, idProducto);

            // Ejecuta la consulta SQL para actualizar la cantidad del inventario.
            int affectedRows = stmt.executeUpdate();

            // Verifica si se ha actualizado alguna fila.
            if (affectedRows > 0) {
                // Retorna true si se ha actualizado la cantidad del inventario exitosamente.
                return true;
            } else {
                // Retorna false si no se ha actualizado ninguna fila (es decir, no se encontró el producto).
                return false;
            }
        } catch (SQLException e) {
            // En caso de una excepción SQL, imprime la traza de la excepción y retorna false para indicar un error.
            e.printStackTrace();
            return false;
        }
    }

    public static boolean revisarStock() {
        boolean isLowStock = false;

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = Conectar.abrirConexion();  // Usando tu método para abrir la conexión
            String sql = "SELECT Categorias.categoria, SUM(InventarioExistente.cantidad) AS total_cantidad " +
                    "FROM InventarioExistente " +
                    "INNER JOIN Productos ON InventarioExistente.idInventario = Productos.InventarioExistente_idInventario " +
                    "INNER JOIN Categorias ON Productos.Categorias_idCategoria = Categorias.idCategoria " +
                    "GROUP BY Categorias.categoria " +
                    "HAVING SUM(InventarioExistente.cantidad) < 10";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                // Si hay al menos un resultado, significa que hay stock bajo en alguna categoría
                isLowStock = true;
                do {
                    String categoria = rs.getString("categoria");
                    int totalCantidad = rs.getInt("total_cantidad");
                    JOptionPane.showMessageDialog(null, "Alerta: Stock bajo en la categoría '" + categoria +
                            "' con un total de " + totalCantidad + " unidades.", "Alerta de Stock", JOptionPane.WARNING_MESSAGE);
                } while (rs.next());
            } else {
                // No hay stock bajo
                System.out.println("El stock está adecuado en todas las categorías.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al revisar el stock: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Cerrar recursos
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close(); // Asumiendo que tu método abrirConexion() no maneja el cierre de la conexión
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }

        return isLowStock;
    }

    public static boolean insertarInventarioHistorico(String accion, int cantidad, String descripcion, int idProducto, int idUsuario) {
        boolean exito = false;
        Connection conexion = null;
        PreparedStatement preparedStatement = null;

        try {
            // Obtener una conexión de la clase Conectar
            conexion = Conectar.abrirConexion();

            // Consulta SQL para insertar datos en la tabla InventarioHistorico
            String sql = "INSERT INTO InventarioHistorico (accion, cantidad, descripcion, fecha, borrado, Productos_idProducto, Empleados_idEmpleados) VALUES (?, ?, ?, ?, ?, ?, ?)";

            // Crear una declaración preparada
            preparedStatement = conexion.prepareStatement(sql);

            // Establecer los valores de los parámetros
            preparedStatement.setString(1, accion);
            preparedStatement.setInt(2, cantidad);
            preparedStatement.setString(3, descripcion);

            // Obtener la fecha actual del sistema y convertirla a un Timestamp
            Calendar calendar = Calendar.getInstance();
            java.util.Date fechaActual = calendar.getTime();
            Timestamp timestamp = new Timestamp(fechaActual.getTime());

            preparedStatement.setTimestamp(4, timestamp);
            if(accion.equals("Borrado")) {
            	preparedStatement.setBoolean(5, true);
            }else {
            	preparedStatement.setBoolean(5, false);
            }
            preparedStatement.setInt(6, idProducto);
            preparedStatement.setInt(7, idUsuario);

            // Ejecutar la consulta y verificar si se insertaron filas
            int filasInsertadas = preparedStatement.executeUpdate();
            if (filasInsertadas > 0) {
                exito = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Cerrar la conexión y la declaración preparada
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (conexion != null) {
                    conexion.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return exito;
    }

    @Override
    public boolean borrar(int idInventario) {
        return false;
    }

    @Override
    public String toString() {
        return "Bl.Inventario{" +
                "idInventario=" + idInventario +
                ", accion='" + accion + '\'' +
                ", fecha=" + fecha +
                ", modeloProducto='" + modeloProducto + '\'' +
                ", nombreEmpleado='" + nombreEmpleado + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", borrado=" + borrado +
                ", cantidad=" + cantidad +
                '}';
    }
}
