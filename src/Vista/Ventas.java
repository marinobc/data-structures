package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import Bl.Cliente;
import Bl.Empleado;
import Bl.Producto;
import Bl.Venta;
import Util.EmpleadoActual;

public class Ventas extends JPanel {
    private JPanel panelArriba;
    private JComboBox<String> cbMarca;
    private JComboBox<String> cbCategoria;
    private JPanel panelCentro;
    private JScrollPane paneProductos;
    private JTable tableProductos;
    private DefaultTableModel modelo;
    private JLabel lblMarca;
    private JLabel lblCategoria;
    private JPanel panelAbajo;
    private JButton btnVender;

    private ArrayList<Venta> listaVentas = new ArrayList<>();
    private List<Producto> listaProductos;
    private JLabel lblVentas;
    private Component horizontalStrut;
    private Component horizontalStrut_1;

    private Navegador navigator;



    public Ventas() {
        initComponents();
        initLayout();
        initListeners();
        inicializarCombos();
        inicializarTabla();
        actualizarTabla();
    }

    public void setNavigator(Navegador navigator) {
        this.navigator = navigator;
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 0));

        panelArriba = new PanelRedondeado(10, new Color(238, 240, 242));
        add(panelArriba, BorderLayout.NORTH);

        panelCentro = new JPanel();
        add(panelCentro, BorderLayout.CENTER);

        paneProductos = new JScrollPane();
        tableProductos = new JTable();
        tableProductos.setCellSelectionEnabled(true);
        tableProductos.setFillsViewportHeight(true);
        tableProductos.setColumnSelectionAllowed(true);
        modelo = new DefaultTableModel();
        tableProductos.setModel(modelo);
        tableProductos.setRowHeight(35);
        paneProductos.setViewportView(tableProductos);

        panelAbajo = new PanelRedondeado(10, new Color(88, 119, 146));
        add(panelAbajo, BorderLayout.SOUTH);

        btnVender = new JButton("Vender Producto");
        btnVender.setFont(new Font("Open Sans", Font.BOLD, 14));
        btnVender.setForeground(new Color(255, 255, 255));
        btnVender.setBackground(new Color(6, 186, 99));
        btnVender.setBorderPainted(false);
    }

    private void initLayout() {
        GridBagLayout gbl_panelArriba = new GridBagLayout();
        gbl_panelArriba.columnWidths = new int[]{112, 112, 112, 112, 0};
        gbl_panelArriba.rowHeights = new int[]{28, 28, 0};
        gbl_panelArriba.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
        gbl_panelArriba.rowWeights = new double[]{0.0, 0.0, Double.MIN_VALUE};
        panelArriba.setLayout(gbl_panelArriba);

        horizontalStrut = Box.createHorizontalStrut(20);
        GridBagConstraints gbc_horizontalStrut = new GridBagConstraints();
        gbc_horizontalStrut.weightx = 0.4;
        gbc_horizontalStrut.fill = GridBagConstraints.BOTH;
        gbc_horizontalStrut.insets = new Insets(0, 0, 5, 5);
        gbc_horizontalStrut.gridx = 0;
        gbc_horizontalStrut.gridy = 0;
        panelArriba.add(horizontalStrut, gbc_horizontalStrut);

        lblVentas = new JLabel("Ventas");
        lblVentas.setHorizontalAlignment(SwingConstants.CENTER);
        lblVentas.setForeground(Color.BLACK);
        lblVentas.setFont(new Font("Open Sans", Font.BOLD, 20));
        GridBagConstraints gbc_lblVentas = new GridBagConstraints();
        gbc_lblVentas.gridwidth = 2;
        gbc_lblVentas.fill = GridBagConstraints.BOTH;
        gbc_lblVentas.insets = new Insets(0, 0, 5, 5);
        gbc_lblVentas.gridx = 1;
        gbc_lblVentas.gridy = 0;
        panelArriba.add(lblVentas, gbc_lblVentas);

        horizontalStrut_1 = Box.createHorizontalStrut(20);
        GridBagConstraints gbc_horizontalStrut_1 = new GridBagConstraints();
        gbc_horizontalStrut_1.weightx = 0.4;
        gbc_horizontalStrut_1.fill = GridBagConstraints.BOTH;
        gbc_horizontalStrut_1.insets = new Insets(0, 0, 5, 0);
        gbc_horizontalStrut_1.gridx = 3;
        gbc_horizontalStrut_1.gridy = 0;
        panelArriba.add(horizontalStrut_1, gbc_horizontalStrut_1);

        lblMarca = new JLabel("Filtrar por Marca");
        lblMarca.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblMarca = new GridBagConstraints();
        gbc_lblMarca.fill = GridBagConstraints.BOTH;
        gbc_lblMarca.insets = new Insets(0, 0, 0, 5);
        gbc_lblMarca.gridx = 0;
        gbc_lblMarca.gridy = 1;
        panelArriba.add(lblMarca, gbc_lblMarca);
        cbMarca = new JComboBox<>();
        GridBagConstraints gbc_cbMarca = new GridBagConstraints();
        gbc_cbMarca.anchor = GridBagConstraints.WEST;
        gbc_cbMarca.fill = GridBagConstraints.VERTICAL;
        gbc_cbMarca.insets = new Insets(0, 0, 0, 5);
        gbc_cbMarca.gridx = 1;
        gbc_cbMarca.gridy = 1;
        panelArriba.add(cbMarca, gbc_cbMarca);

        lblCategoria = new JLabel("Filtrar por Categoria");
        lblCategoria.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblCategoria = new GridBagConstraints();
        gbc_lblCategoria.fill = GridBagConstraints.BOTH;
        gbc_lblCategoria.insets = new Insets(0, 0, 0, 5);
        gbc_lblCategoria.gridx = 2;
        gbc_lblCategoria.gridy = 1;
        panelArriba.add(lblCategoria, gbc_lblCategoria);
        cbCategoria = new JComboBox<>();
        GridBagConstraints gbc_cbCategoria = new GridBagConstraints();
        gbc_cbCategoria.anchor = GridBagConstraints.WEST;
        gbc_cbCategoria.fill = GridBagConstraints.VERTICAL;
        gbc_cbCategoria.gridx = 3;
        gbc_cbCategoria.gridy = 1;
        panelArriba.add(cbCategoria, gbc_cbCategoria);

        panelCentro.setLayout(new BoxLayout(panelCentro, BoxLayout.X_AXIS));
        panelCentro.add(paneProductos);

        panelAbajo.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        panelAbajo.add(btnVender);

        JButton btnVentas = new JButton("Ventas Realizadas");
        btnVentas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (navigator != null) {
                    navigator.cambiarTarjeta("VentasRealizadas");
                }
            }
        });
        btnVentas.setForeground(new Color(6, 186, 99));
        btnVentas.setFont(new Font("Open Sans", Font.BOLD, 14));
        btnVentas.setBorderPainted(false);
        btnVentas.setBackground(Color.WHITE);
        panelAbajo.add(btnVentas);
    }

    private void initListeners() {
        cbMarca.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarTabla();
            }
        });

        cbCategoria.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarTabla();
            }
        });

        btnVender.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarDialogoVenta();
            }
        });
    }

    private void inicializarCombos() {
        llenarComboBox(cbMarca, Producto.obtenerNombresDeMarcas());
        llenarComboBox(cbCategoria, Producto.obtenerNombresDeCategorias());
    }

    private void llenarComboBox(JComboBox<String> comboBox, List<String> items) {
        comboBox.addItem(null);
        for (String item : items) {
            comboBox.addItem(item);
        }
    }

    private void inicializarTabla() {
        modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Aquí establecemos que solo la columna 8 (índice 7) es editable
                return column == 8;
            }
        };

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Descripción");
        modelo.addColumn("Modelo");
        modelo.addColumn("Precio");
        modelo.addColumn("Marca");
        modelo.addColumn("Categoría");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Vender");

        tableProductos.setModel(modelo);
        tableProductos.setRowHeight(35);
        paneProductos.setViewportView(tableProductos);

        // Establecer un editor personalizado para la columna "Vender"
        tableProductos.getColumnModel().getColumn(8).setCellEditor(new EditorSpinner(this));
    }


    public void actualizarListaVentas(int row, int cantidad) {
        int idProducto = obtenerIdProducto(row);
        Venta ventaExistente = obtenerVentaPorIdProducto(idProducto);

        if (cantidad > 0) {
            if (ventaExistente == null) {
                listaVentas.add(new Venta(idProducto, cantidad));
            } else {
                ventaExistente.setCantidad(cantidad);
            }
        } else {
            listaVentas.remove(ventaExistente);
        }
        System.out.println(listaVentas.toString());
    }

    private Venta obtenerVentaPorIdProducto(int idProducto) {
        for (Venta venta : listaVentas) {
            if (venta.getIdProducto() == idProducto) {
                return venta;
            }
        }
        return null;
    }

    public void actualizarTabla() {
        modelo.setRowCount(0);

        String marcaSeleccionada = (String) cbMarca.getSelectedItem();
        String categoriaSeleccionada = (String) cbCategoria.getSelectedItem();

        List<Producto> productos = Producto.filtrarPorMarcaYCategoria(marcaSeleccionada, categoriaSeleccionada);

        for (Producto producto : productos) {
            int idProducto = producto.getIdProducto();
            int cantidadVenta = obtenerCantidadDeVenta(idProducto);

            modelo.addRow(new Object[]{
                    producto.getIdProducto(),
                    producto.getNombre(),
                    producto.getDescripcion(),
                    producto.getModelo(),
                    producto.getPrecio(),
                    producto.getMarca(),
                    producto.getCategoria(),
                    producto.getCantidad(),
                    cantidadVenta  // Asumiendo que esta es la columna del spinner
            });
        }
    }


    private int obtenerCantidadDeVenta(int idProducto) {
        for (Venta venta : listaVentas) {
            if (venta.getIdProducto() == idProducto) {
                return venta.getCantidad();
            }
        }
        return 0;
    }

    private void mostrarDialogoVenta() {

        // Finalizar la edición de la celda si está en curso
        if (tableProductos.getCellEditor() != null) {
            tableProductos.getCellEditor().stopCellEditing();
        }

        if (listaVentas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione al menos un producto para vender", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JPanel panelVenta = new JPanel(new GridLayout(0, 1));
        double precioTotal = 0;

        for (Venta venta : listaVentas) {
            int idProducto = venta.getIdProducto();
            String detalleProducto = obtenerDetalleProductoDeTablaPorId(idProducto, venta.getCantidad());
            if (detalleProducto != null) {
                panelVenta.add(new JLabel(detalleProducto));
                precioTotal += obtenerPrecioTotalProducto(idProducto, venta.getCantidad());
            }
        }

        panelVenta.add(new JLabel("Precio total de la venta: " + precioTotal));

        JComboBox<String> cbClientes = new JComboBox<>();
        llenarComboBoxClientes(cbClientes);
        AutoCompleteDecorator.decorate(cbClientes);
        panelVenta.add(new JLabel("Seleccione el cliente:"));
        panelVenta.add(cbClientes);

        int result = JOptionPane.showConfirmDialog(null, panelVenta, "Detalles de la Venta", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION && cbClientes.getSelectedItem() != null) {
            String clienteSeleccionado = cbClientes.getSelectedItem().toString();
            int idCliente = obtenerIdClienteDesdeString(clienteSeleccionado);

            int idEmpleado = EmpleadoActual.getEmpleado().getIdEmpleado();
            int idVenta = Venta.crearVenta(precioTotal, idEmpleado, idCliente);

            for (Venta venta : listaVentas) {
                int idProducto = venta.getIdProducto();
                int cantidadVendida = venta.getCantidad();
                double precioUnitario = obtenerPrecioUnitarioProducto(idProducto);
                double precioTotalProducto = precioUnitario * cantidadVendida;

                Venta.crearVentaProducto(cantidadVendida, precioUnitario, precioTotalProducto, idVenta, idProducto);

                // Obtener el modelo y la cantidad actual del producto
                String modeloProducto = obtenerModeloProductoPorId(idProducto);
                int cantidadActualEnInventario = obtenerCantidadActualEnInventario(idProducto);

                // Calcular la nueva cantidad en inventario
                int nuevaCantidadEnInventario = cantidadActualEnInventario - cantidadVendida;

                Bl.Inventario.insertarInventarioHistorico("Venta", cantidadVendida, "Venta del producto " + modeloProducto, idProducto, idEmpleado);
                Bl.Inventario.modificarInventario(idProducto, nuevaCantidadEnInventario);
            }


            Bl.Inventario.revisarStock();
            listaVentas.clear();
            actualizarTabla();

        }
    }

    private int obtenerCantidadActualEnInventario(int idProducto) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if ((Integer) modelo.getValueAt(i, 0) == idProducto) {
                return (Integer) modelo.getValueAt(i, 7); // El índice 7 representa la columna "Cantidad"
            }
        }
        return 0; // Devuelve 0 si no se encuentra el producto
    }

    private String obtenerModeloProductoPorId(int idProducto) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if ((Integer) modelo.getValueAt(i, 0) == idProducto) {
                return (String) modelo.getValueAt(i, 3); // El índice 3 representa la columna "Modelo"
            }
        }
        return ""; // Devuelve una cadena vacía si no se encuentra el modelo
    }


    // Método para obtener el precio unitario de un producto por ID
    private double obtenerPrecioUnitarioProducto(int idProducto) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if ((Integer) modelo.getValueAt(i, 0) == idProducto) {
                return (Double) modelo.getValueAt(i, 4);
            }
        }
        return 0;
    }

    private void llenarComboBoxClientes(JComboBox<String> comboBox) {
        List<Cliente> clientes = Cliente.listarEstatico();
        for (Cliente cliente : clientes) {
            comboBox.addItem(cliente.getCarnet() + " - " + cliente.getNombre() + " - " + cliente.getIdCliente());
        }
    }

    private int obtenerIdClienteDesdeString(String clienteString) {
        // Implementa la lógica para extraer el ID del cliente del string
        // Por ejemplo, si el string es "Nombre - ID", extrae y devuelve el ID
        // Esta es solo una implementación de ejemplo, ajústala según tus necesidades
        String[] partes = clienteString.split(" - ");
        return Integer.parseInt(partes[partes.length - 1]); // Asumiendo que el ID es la última parte después de " - "
    }

    private int obtenerIdProducto(int row) {
        return (Integer) modelo.getValueAt(row, 0);
    }

    private double obtenerPrecioTotalProducto(int idProducto, int cantidad) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if ((Integer) modelo.getValueAt(i, 0) == idProducto) {
                double precio = (Double) modelo.getValueAt(i, 4);
                return precio * cantidad;
            }
        }
        return 0;
    }

    private String obtenerDetalleProductoDeTablaPorId(int idProducto, int cantidad) {
        DefaultTableModel modelo = (DefaultTableModel) tableProductos.getModel();
        for (int i = 0; i < modelo.getRowCount(); i++) {
            int productoIdEnTabla = (Integer) modelo.getValueAt(i, 0);
            if (productoIdEnTabla == idProducto) {
                String modeloProducto = (String) modelo.getValueAt(i, 3);
                double precioProducto = (Double) modelo.getValueAt(i, 4);
                return "Producto: " + modeloProducto + " - Cantidad: " + cantidad + " - Precio total: " + precioProducto * cantidad;
            }
        }
        return null;
    }

    public JTable getTableProductos() {
        return tableProductos;
    }

    public void setEmpleado(Empleado empleado) {
        System.out.println(empleado.toString());
    }
}