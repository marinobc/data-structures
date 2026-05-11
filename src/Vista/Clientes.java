package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import Bl.Cliente;

public class Clientes extends JPanel {
    private static final long serialVersionUID = 1L;
    private JButton btnAgregar;
    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;
    private Navegador navegador;

    public Clientes() {
        initComponents();
        initListeners();
        inicializarTabla();
        actualizarTabla();
    }

    public void setNavigator(Navegador navegador) {
        this.navegador = navegador;
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 0));

        PanelRedondeado panelControl = new PanelRedondeado(10, new Color(238, 240, 242));
        add(panelControl, BorderLayout.NORTH);
        panelControl.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

        JLabel lblTitulo = new JLabel("Clientes");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setFont(new Font("Open Sans", Font.BOLD, 20));
        panelControl.add(lblTitulo);

        JScrollPane scrollPaneClientes = new JScrollPane();
        tablaClientes = new JTable();
        tablaClientes.setRowHeight(35);
        modeloTabla = new DefaultTableModel();
        tablaClientes.setModel(modeloTabla);
        scrollPaneClientes.setViewportView(tablaClientes);
        add(scrollPaneClientes, BorderLayout.CENTER);

        JLabel etiqueta = new JLabel("New label");
        scrollPaneClientes.setColumnHeaderView(etiqueta);

        PanelRedondeado panelSur = new PanelRedondeado(10, new Color(88, 119, 146));
        add(panelSur, BorderLayout.SOUTH);
        panelSur.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 5));

        btnAgregar = new JButton("Añadir Cliente");
        btnAgregar.setFont(new Font("Open Sans", Font.BOLD, 14));
        btnAgregar.setForeground(new Color(255, 255, 255));
        btnAgregar.setBackground(new Color(6, 186, 99));
        btnAgregar.setBorderPainted(false);
        panelSur.add(btnAgregar);
    }

    private void inicializarTabla() {
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Apellido");
        modeloTabla.addColumn("Carnet");
        modeloTabla.addColumn("Eliminar");

        tablaClientes.getColumnModel().getColumn(modeloTabla.findColumn("Eliminar")).setCellRenderer(new RenderizadorBotonPersonalizado());

        actualizarTabla();
    }

    public void actualizarTabla() {
        modeloTabla.setRowCount(0);

        List<Cliente> clientes = Cliente.listarEstatico();
        for (Cliente cliente : clientes) {
            if (!cliente.isBorrado()) {
                modeloTabla.addRow(new Object[]{
                        cliente.getIdCliente(),
                        cliente.getNombre(),
                        cliente.getApellido(),
                        cliente.getCarnet(),
                        "Eliminar"
                });
            }
        }
    }

    private void initListeners() {

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (navegador != null) {
                    navegador.cambiarTarjeta("RegistroCliente");
                }
            }
        });

        tablaClientes.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tablaClientes.rowAtPoint(e.getPoint());
                int column = tablaClientes.columnAtPoint(e.getPoint());

                if (column == modeloTabla.findColumn("Eliminar")) {
                    String nombreCliente = modeloTabla.getValueAt(row, modeloTabla.findColumn("Nombre")).toString();
                    int confirm = JOptionPane.showConfirmDialog(
                            Clientes.this,
                            "¿Está seguro de que quiere eliminar al cliente \"" + nombreCliente + "\"?",
                            "Eliminar Cliente",
                            JOptionPane.YES_NO_OPTION);

                    if (confirm == JOptionPane.YES_OPTION) {
                        eliminarCliente(row);
                    }
                }

                if (column == modeloTabla.findColumn("Modificar")) {
                    String nombreCliente = modeloTabla.getValueAt(row, modeloTabla.findColumn("Nombre")).toString();
                    int confirm = JOptionPane.showConfirmDialog(
                            Clientes.this,
                            "¿Está seguro de que quiere modificar al cliente \"" + nombreCliente + "\"?",
                            "Modificar Producto",
                            JOptionPane.YES_NO_OPTION);

                    if (confirm == JOptionPane.YES_OPTION) {
                    }
                }
            }
        });
    }

    private void eliminarCliente(int row) {
        int idCliente = obtenerIdCliente(row);
        Cliente cliente = new Cliente();

        try {
            Boolean resultado = cliente.borrar(idCliente);
            if (resultado != null && resultado) {
                JOptionPane.showMessageDialog(
                        this,
                        "El cliente se eliminó correctamente.",
                        "Cliente Eliminado",
                        JOptionPane.INFORMATION_MESSAGE);
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Error al eliminar el cliente. Por favor verifique la conexión a la base de datos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error inesperado al eliminar el cliente.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private int obtenerIdCliente(int row) {
        return (Integer) modeloTabla.getValueAt(row, 0);
    }
}