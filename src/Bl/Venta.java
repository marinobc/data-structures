package Bl;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Venta implements Operacion{
	
	private int idProducto;
	private int cantidad;
	private double precioUnitario;
	private double precioTotal;
	
	
	
    public Venta(int idProducto, int cantidad) {
		super();
		this.idProducto = idProducto;
		this.cantidad = cantidad;
	}

	public Venta(int idProducto, int cantidad, double precioUnitario, double precioTotal) {
		this.idProducto = idProducto;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
		this.precioTotal = precioTotal;
	}

	public Venta() {
		
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public double getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(double precioTotal) {
		this.precioTotal = precioTotal;
	}

	@Override
	public List<VentaDetalle> listar() {
		List<VentaDetalle> listaVentas = new ArrayList<>();
		String sql = "SELECT Ventas.idVenta, Productos.modelo, VentasProductos.cantidad, " +
				"VentasProductos.precioUnitario, VentasProductos.precioTotal, Ventas.fecha, " +
				"Clientes.carnet, Empleados.alias FROM VentasProductos " +
				"INNER JOIN Ventas ON VentasProductos.Ventas_idVenta = Ventas.idVenta " +
				"INNER JOIN Productos ON VentasProductos.Productos_idProducto = Productos.idProducto " +
				"INNER JOIN Clientes ON Ventas.Clientes_idCliente = Clientes.idCliente " +
				"INNER JOIN Empleados ON Ventas.Empleados_idEmpleados = Empleados.idEmpleados " +
				"ORDER BY Ventas.idVenta ASC";

		try (Connection conexion = Conectar.abrirConexion();
			 PreparedStatement pstmt = conexion.prepareStatement(sql);
			 ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {
				VentaDetalle ventaDetalle = new VentaDetalle();
				ventaDetalle.setIdVenta(rs.getInt("idVenta"));
				ventaDetalle.setModelo(rs.getString("modelo"));
				ventaDetalle.setCantidad(rs.getInt("cantidad"));
				ventaDetalle.setPrecioUnitario(rs.getDouble("precioUnitario"));
				ventaDetalle.setPrecioTotal(rs.getDouble("precioTotal"));
				ventaDetalle.setFecha(rs.getTimestamp("fecha"));
				ventaDetalle.setCarnet(rs.getString("carnet"));
				ventaDetalle.setAlias(rs.getString("alias"));

				listaVentas.add(ventaDetalle);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listaVentas;
	}

	public static int crearVenta(double precioTotal, int idEmpleado, int idCliente) {
		// Obtener la fecha y hora actual
		LocalDateTime fechaHoraActual = LocalDateTime.now();

		// Convertir LocalDateTime a Timestamp
		Timestamp timestamp = Timestamp.valueOf(fechaHoraActual);

		Connection conexion = null;
		PreparedStatement preparedStatement = null;
		ResultSet generatedKeys = null;
		int ventaId = -1;

		try {
			// Establecer conexión a la base de datos
			conexion = Conectar.abrirConexion();

			String sql = "INSERT INTO Ventas (fecha, total, borrado, Clientes_idCliente, Empleados_idEmpleados) " +
					"VALUES (?, ?, false, ?, ?)";

			preparedStatement = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			preparedStatement.setTimestamp(1, timestamp);
			preparedStatement.setDouble(2, precioTotal);
			preparedStatement.setInt(3, idCliente);
			preparedStatement.setInt(4, idEmpleado);

			// Ejecutar la inserción
			int filasAfectadas = preparedStatement.executeUpdate();

			// Verificar si se insertaron filas y obtiene el ID generado
			if (filasAfectadas > 0) {
				generatedKeys = preparedStatement.getGeneratedKeys();
				if (generatedKeys.next()) {
					ventaId = generatedKeys.getInt(1);
				}
			}

			// Cerrar los recursos
			if (generatedKeys != null) {
				generatedKeys.close();
			}
			if (preparedStatement != null) {
				preparedStatement.close();
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (conexion != null) {
				Conectar.cerrarConexion(conexion);
			}
		}

		return ventaId;
	}
	
	public static void crearVentaProducto(int cantidad, double precioUnitario, double precioTotal, int idVenta, int idProducto) {
        String sql = "INSERT INTO VentasProductos (cantidad, precioUnitario, precioTotal, Ventas_idVenta, Productos_idProducto) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = Conectar.abrirConexion();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setInt(1, cantidad);
            pstmt.setDouble(2, precioUnitario);
            pstmt.setDouble(3, precioTotal);
            pstmt.setInt(4, idVenta);
            pstmt.setInt(5, idProducto);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean borrar(int id) {
        return false;
    }

	@Override
	public String toString() {
		return "Venta [idProducto=" + idProducto + ", cantidad=" + cantidad + "]";
	}
    
    
}
