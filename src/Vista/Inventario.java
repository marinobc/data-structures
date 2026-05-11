package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import Bl.Producto;
import Util.EmpleadoActual;

public class Inventario extends JPanel {
    private static final long serialVersionUID = 1L;
    private JPanel panelArriba;
    private JComboBox<String> cbMarca;
    private JComboBox<String> cbCategoria;
    private JPanel panelCentro;
    private JScrollPane paneProductos;
    private JTable tablaProductos;
    private DefaultTableModel modelo;
    private JLabel etiquetaMarca;
    private JLabel etiquetaCategoria;
    private JPanel panelAbajo;
    private JButton btnAgregar;

    private Navegador navegador;
    private JLabel etiquetaTitulo;
    private Component horizontalStrut;
    private Component horizontalStrut_1;

    public Inventario() {
        inicializarComponentes();
        inicializarDiseño();
        inicializarEventos();
        inicializarCombos();
        inicializarTabla();
        actualizarTabla();
    }

    public void setNavigator(Navegador navegador) {
        this.navegador = navegador;
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(0, 0));
        panelArriba = new PanelRedondeado(10, new Color(238, 240, 242));
        add(panelArriba, BorderLayout.NORTH);
        panelCentro = new JPanel();
        add(panelCentro, BorderLayout.CENTER);
        paneProductos = new JScrollPane();
        tablaProductos = new JTable();
        tablaProductos.setEnabled(false);
        modelo = new DefaultTableModel();
        tablaProductos.setModel(modelo);
        tablaProductos.setRowHeight(35);
        paneProductos.setViewportView(tablaProductos);
        panelAbajo = new PanelRedondeado(10, new Color(88, 119, 146));
        add(panelAbajo, BorderLayout.SOUTH);
        btnAgregar = new JButton("Añadir Producto");
        btnAgregar.setFont(new Font("Open Sans", Font.BOLD, 14));
        btnAgregar.setForeground(new Color(255, 255, 255));
        btnAgregar.setBackground(new Color(6, 186, 99));
        btnAgregar.setBorderPainted(false);
    }

    private void inicializarDiseño() {
        GridBagLayout gbl_panelArriba = new GridBagLayout();
        gbl_panelArriba.columnWidths = new int[] {50, 50, 50, 50};
        gbl_panelArriba.rowHeights = new int[] {30, 30};
        gbl_panelArriba.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0};
        gbl_panelArriba.rowWeights = new double[]{0.0, 0.0};
        panelArriba.setLayout(gbl_panelArriba);

        horizontalStrut = Box.createHorizontalStrut(20);
        GridBagConstraints gbc_horizontalStrut = new GridBagConstraints();
        gbc_horizontalStrut.weightx = 0.4;
        gbc_horizontalStrut.fill = GridBagConstraints.BOTH;
        gbc_horizontalStrut.insets = new Insets(0, 0, 5, 5);
        gbc_horizontalStrut.gridx = 0;
        gbc_horizontalStrut.gridy = 0;
        panelArriba.add(horizontalStrut, gbc_horizontalStrut);

        etiquetaTitulo = new JLabel("Inventario");
        etiquetaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaTitulo.setForeground(Color.BLACK);
        etiquetaTitulo.setFont(new Font("Open Sans", Font.BOLD, 20));
        GridBagConstraints gbc_etiquetaTitulo = new GridBagConstraints();
        gbc_etiquetaTitulo.gridwidth = 2;
        gbc_etiquetaTitulo.fill = GridBagConstraints.BOTH;
        gbc_etiquetaTitulo.insets = new Insets(0, 0, 5, 5);
        gbc_etiquetaTitulo.gridx = 1;
        gbc_etiquetaTitulo.gridy = 0;
        panelArriba.add(etiquetaTitulo, gbc_etiquetaTitulo);

        horizontalStrut_1 = Box.createHorizontalStrut(20);
        GridBagConstraints gbc_horizontalStrut_1 = new GridBagConstraints();
        gbc_horizontalStrut_1.weightx = 0.4;
        gbc_horizontalStrut_1.fill = GridBagConstraints.BOTH;
        gbc_horizontalStrut_1.insets = new Insets(0, 0, 5, 0);
        gbc_horizontalStrut_1.gridx = 3;
        gbc_horizontalStrut_1.gridy = 0;
        panelArriba.add(horizontalStrut_1, gbc_horizontalStrut_1);

        etiquetaMarca = new JLabel("Filtrar por Marca");
        etiquetaMarca.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_etiquetaMarca = new GridBagConstraints();
        gbc_etiquetaMarca.fill = GridBagConstraints.BOTH;
        gbc_etiquetaMarca.insets = new Insets(0, 0, 0, 5);
        gbc_etiquetaMarca.gridx = 0;
        gbc_etiquetaMarca.gridy = 1;
        panelArriba.add(etiquetaMarca, gbc_etiquetaMarca);
        cbMarca = new JComboBox<>();
        GridBagConstraints gbc_cbMarca = new GridBagConstraints();
        gbc_cbMarca.anchor = GridBagConstraints.WEST;
        gbc_cbMarca.fill = GridBagConstraints.VERTICAL;
        gbc_cbMarca.insets = new Insets(0, 0, 0, 5);
        gbc_cbMarca.gridx = 1;
        gbc_cbMarca.gridy = 1;
        panelArriba.add(cbMarca, gbc_cbMarca);

        etiquetaCategoria = new JLabel("Filtrar por Categoría");
        etiquetaCategoria.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_etiquetaCategoria = new GridBagConstraints();
        gbc_etiquetaCategoria.fill = GridBagConstraints.BOTH;
        gbc_etiquetaCategoria.insets = new Insets(0, 0, 0, 5);
        gbc_etiquetaCategoria.gridx = 2;
        gbc_etiquetaCategoria.gridy = 1;
        panelArriba.add(etiquetaCategoria, gbc_etiquetaCategoria);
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
        panelAbajo.add(btnAgregar);
    }

    private void inicializarEventos() {
        cbMarca.addActionListener(e -> actualizarTabla());
        cbCategoria.addActionListener(e -> actualizarTabla());

        tablaProductos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaProductos.rowAtPoint(e.getPoint());
                int columna = tablaProductos.columnAtPoint(e.getPoint());

                if (columna == modelo.findColumn("Eliminar")) {
                    String modeloProducto = obtenerModelo(fila);
                    int confirmacion = JOptionPane.showConfirmDialog(
                            Inventario.this,
                            "¿Está seguro de que quiere eliminar el producto \"" + modeloProducto + "\"?",
                            "Eliminar Producto",
                            JOptionPane.YES_NO_OPTION);

                    if (confirmacion == JOptionPane.YES_OPTION) {
                        eliminarProducto(fila);
                    }
                }
            }
        });

        btnAgregar.addActionListener(e -> {
            if (navegador != null) {
                navegador.cambiarTarjeta("RegistroProducto");
            }
        });
    }

    private void inicializarCombos() {
        List<String> marcas = Producto.obtenerNombresDeMarcas();
        cbMarca.addItem(null);
        for (String marca : marcas) {
            cbMarca.addItem(marca);
        }

        List<String> categorías = Producto.obtenerNombresDeCategorias();
        cbCategoria.addItem(null);
        for (String categoría : categorías) {
            cbCategoria.addItem(categoría);
        }
    }

    private void inicializarTabla() {
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Descripción");
        modelo.addColumn("Modelo");
        modelo.addColumn("Precio");
        modelo.addColumn("Marca");
        modelo.addColumn("Categoría");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Eliminar");

        tablaProductos.getColumnModel().getColumn(modelo.findColumn("Eliminar")).setCellRenderer(new RenderizadorBotonPersonalizado());
    }

    public void actualizarTabla() {
        modelo.setRowCount(0);

        String marcaSeleccionada = (String) cbMarca.getSelectedItem();
        String categoríaSeleccionada = (String) cbCategoria.getSelectedItem();

        List<Producto> productos = Producto.filtrarPorMarcaYCategoria(marcaSeleccionada, categoríaSeleccionada);

        for (Producto producto : productos) {
            modelo.addRow(new Object[]{
                    producto.getIdProducto(),
                    producto.getNombre(),
                    producto.getDescripcion(),
                    producto.getModelo(),
                    producto.getPrecio(),
                    producto.getMarca(),
                    producto.getCategoria(),
                    producto.getCantidad(),
                    "Eliminar"
            });
        }
    }

    private void eliminarProducto(int fila) {
        try {
            int idProducto = obtenerIdProducto(fila);
            int cantidad = obtenerCantidad(fila);
            String modelo = obtenerModelo(fila);

            Bl.Inventario inventario = new Bl.Inventario();
            inventario.modificarInventario(idProducto, 0);
            inventario.insertarInventarioHistorico("Borrado", cantidad, "Borrado de producto "+modelo, idProducto, EmpleadoActual.getEmpleado().getIdEmpleado());

            actualizarTabla();

            JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar el producto: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int obtenerIdProducto(int fila) {
        return (Integer) modelo.getValueAt(fila, 0);
    }

    private String obtenerModelo(int fila) {
        return (String) modelo.getValueAt(fila, 3);
    }

    private int obtenerCantidad(int fila) {
        return (int) modelo.getValueAt(fila, 7);
    }
}
