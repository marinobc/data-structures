package Bl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Producto extends Item implements Operacion {

    private int idProducto;
    private String nombre;
    private String modelo;
    private double precio;
    private String marca;
    private String categoria;

    public Producto() {
    }

    public Producto(int idProducto, String nombre, String descripcion, String modelo, double precio, String marca, String categoria, int cantidad, boolean borrado) {
        super(descripcion, borrado, cantidad);
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.modelo = modelo;
        this.precio = precio;
        this.marca = marca;
        this.categoria = categoria;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();
        Connection conexion = Conectar.abrirConexion();
        if (conexion != null) {
            try {
                String query = "SELECT Productos.idProducto, Productos.nombre, Productos.descripcion, " +
                        "Productos.modelo, Productos.precio, Marcas.marca, Categorias.categoria, " +
                        "InventarioExistente.cantidad FROM Productos INNER JOIN Marcas " +
                        "ON Productos.Marcas_idMarca = Marcas.idMarca INNER JOIN Categorias " +
                        "ON Productos.Categorias_idCategoria = Categorias.idCategoria INNER JOIN " +
                        "InventarioExistente ON Productos.InventarioExistente_idInventario = " +
                        "InventarioExistente.idInventario WHERE Productos.borrado = false AND " +
                        "InventarioExistente.cantidad > 0";

                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(query);

                while (rs.next()) {
                    Producto producto = new Producto(
                            rs.getInt("idProducto"),
                            rs.getString("nombre"),
                            rs.getString("modelo"),
                            rs.getString("descripcion"),
                            rs.getDouble("precio"),
                            rs.getString("marca"),
                            rs.getString("categoria"),
                            rs.getInt("cantidad"),
                            false
                    );
                    productos.add(producto);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                Conectar.cerrarConexion(conexion);
            }
        }
        return productos;
    }
        
    public static List<Producto> listarEstatico() {
        return new Producto().listar();
    }


    public int buscarIdMarca(String nombreMarca) {
        Connection conexion = Conectar.abrirConexion();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int idMarca = -1; // Valor predeterminado si no se encuentra la marca

        try {
            // Consulta SQL
            String sql = "SELECT idMarca FROM Marcas WHERE marca = ?";
            stmt = conexion.prepareStatement(sql);
            stmt.setString(1, nombreMarca);

            // Ejecutar la consulta
            rs = stmt.executeQuery();

            // Si se encuentra la marca, obtiene el ID
            if (rs.next()) {
                idMarca = rs.getInt("idMarca");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Cerrar recursos
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return idMarca;
    }

    public int buscarIdCategoria(String nombreCategoria) {
        Connection conexion = Conectar.abrirConexion();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int idCategoria = -1; // Valor predeterminado si no se encuentra la categoría

        try {
            // Consulta SQL
            String sql = "SELECT idCategoria FROM Categorias WHERE categoria = ?";
            stmt = conexion.prepareStatement(sql);
            stmt.setString(1, nombreCategoria);

            // Ejecutar la consulta
            rs = stmt.executeQuery();

            // Si se encuentra la categoría, obtiene el ID
            if (rs.next()) {
                idCategoria = rs.getInt("idCategoria");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Cerrar recursos
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return idCategoria;
    }

    public int crearProducto(String nombre, String descripcion, String modelo, double precio, int idInventario, int idMarca, int idCategoria) {
        int idGenerado = -1; // Valor por defecto si la inserción falla
        Connection conexion = Conectar.abrirConexion();
        try {
            // Consulta SQL para insertar un producto y obtener la clave generada
            String sql = "INSERT INTO Productos (nombre, descripcion, modelo, precio, borrado, InventarioExistente_idInventario, Marcas_idMarca, Categorias_idCategoria) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement preparedStatement = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, nombre);
            preparedStatement.setString(2, descripcion);
            preparedStatement.setString(3, modelo);
            preparedStatement.setDouble(4, precio);
            preparedStatement.setBoolean(5, false);
            preparedStatement.setInt(6, idInventario);
            preparedStatement.setInt(7, idMarca);
            preparedStatement.setInt(8, idCategoria);

            int filasAfectadas = preparedStatement.executeUpdate();

            if (filasAfectadas == 1) {
                // Si se insertó correctamente, se obtiene la clave generada
                ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    idGenerado = generatedKeys.getInt(1);
                }
            }

            preparedStatement.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return idGenerado;
    }
    
    public static List<String> obtenerNombresDeMarcas() {
        List<String> marcas = new ArrayList<>();
        String consulta = "SELECT Marcas.marca FROM Marcas";
        
        try (Connection conexion = Conectar.abrirConexion();
             PreparedStatement stmt = conexion.prepareStatement(consulta);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                marcas.add(rs.getString("marca"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return marcas;
    }

    public static List<String> obtenerNombresDeCategorias() {
        List<String> categorias = new ArrayList<>();
        String consulta = "SELECT Categorias.categoria FROM Categorias";
        
        try (Connection conexion = Conectar.abrirConexion();
             PreparedStatement stmt = conexion.prepareStatement(consulta);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                categorias.add(rs.getString("categoria"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return categorias;
    }

    public static List<Producto> filtrarPorMarcaYCategoria(String marca, String categoria) {
        List<Producto> productos = new ArrayList<>();
        Connection conexion = Conectar.abrirConexion();
        if (conexion != null) {
            try {
                String query = "SELECT Productos.idProducto, Productos.nombre, Productos.descripcion, " +
                        "Productos.modelo, Productos.precio, Marcas.marca, Categorias.categoria, " +
                        "InventarioExistente.cantidad FROM Productos INNER JOIN Marcas " +
                        "ON Productos.Marcas_idMarca = Marcas.idMarca INNER JOIN Categorias " +
                        "ON Productos.Categorias_idCategoria = Categorias.idCategoria INNER JOIN " +
                        "InventarioExistente ON Productos.InventarioExistente_idInventario = " +
                        "InventarioExistente.idInventario WHERE Productos.borrado = false AND " +
                        "InventarioExistente.cantidad > 0";

                List<String> params = new ArrayList<>();
                if (marca != null && !marca.isEmpty()) {
                    query += " AND Marcas.marca = ?";
                    params.add(marca);
                }

                if (categoria != null && !categoria.isEmpty()) {
                    query += " AND Categorias.categoria = ?";
                    params.add(categoria);
                }

                PreparedStatement pstmt = conexion.prepareStatement(query);

                for (int i = 0; i < params.size(); i++) {
                    pstmt.setString(i + 1, params.get(i));
                }

                ResultSet rs = pstmt.executeQuery();

                while (rs.next()) {
                    Producto producto = new Producto(
                            rs.getInt("idProducto"),
                            rs.getString("nombre"),
                            rs.getString("modelo"),
                            rs.getString("descripcion"),
                            rs.getDouble("precio"),
                            rs.getString("marca"),
                            rs.getString("categoria"),
                            rs.getInt("cantidad"),
                            false
                    );
                    productos.add(producto);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                Conectar.cerrarConexion(conexion);
            }
        }
        return productos;
    }

    @Override
    public boolean borrar(int id) {
        return false;
    }

    @Override
    public String toString() {
        return "Bl.Producto{" +
                "idProducto=" + idProducto +
                ", nombre='" + nombre + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precio=" + precio +
                ", marca='" + marca + '\'' +
                ", categoria='" + categoria + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", borrado=" + borrado +
                ", cantidad=" + cantidad +
                '}';
    }
}
