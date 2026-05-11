package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import Bl.Empleado;

import java.awt.Component;

public class Empleados extends JPanel {

    private static final long serialVersionUID = 1L;
    private JTable tablaEmpleados;
    private DefaultTableModel modeloTabla;

    private Navegador navegador;

    public Empleados() {
        setLayout(new BorderLayout(0, 0));
        JPanel panelControl = new PanelRedondeado(10, new Color(238, 240, 242));
        add(panelControl, BorderLayout.NORTH);
        panelControl.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

        JLabel etiquetaTitulo = new JLabel("Empleados");
        etiquetaTitulo.setFont(new Font("Open Sans", Font.BOLD, 20));
        etiquetaTitulo.setForeground(new Color(0, 0, 0));
        panelControl.add(etiquetaTitulo);

        JPanel panel = new JPanel();
        add(panel, BorderLayout.CENTER);
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        JScrollPane scrollTabla = new JScrollPane();
        panel.add(scrollTabla);

        tablaEmpleados = new JTable();
        tablaEmpleados.setRowHeight(35);
        tablaEmpleados.setShowHorizontalLines(false);
        tablaEmpleados.setShowGrid(false);
        tablaEmpleados.setShowVerticalLines(false);
        tablaEmpleados.setRowSelectionAllowed(false);
        tablaEmpleados.setFillsViewportHeight(true);
        tablaEmpleados.setEnabled(false);
        modeloTabla = new DefaultTableModel();
        tablaEmpleados.setModel(modeloTabla);
        scrollTabla.setViewportView(tablaEmpleados);

        JPanel panelBotones = new PanelRedondeado(10, new Color(88, 119, 146));
        add(panelBotones, BorderLayout.SOUTH);
        panelBotones.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 5));

        JButton btnAgregar = new JButton("Añadir Empleado");
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (navegador != null) {
                    navegador.cambiarTarjeta("RegistroEmpleado");
                }
            }
        });
        btnAgregar.setFont(new Font("Open Sans", Font.BOLD, 14));
        btnAgregar.setForeground(new Color(255, 255, 255));
        btnAgregar.setBackground(new Color(6, 186, 99));
        btnAgregar.setBorderPainted(false);
        btnAgregar.setAlignmentX(Component.RIGHT_ALIGNMENT);
        panelBotones.add(btnAgregar);

        inicializarTabla();
        actualizarTabla();
        agregarListeners();
    }

    public void setNavigator(Navegador navegador) {
        this.navegador = navegador;
    }

    private void inicializarTabla() {
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Usuario");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Apellido");
        modeloTabla.addColumn("Carnet");
        modeloTabla.addColumn("Rol");
        modeloTabla.addColumn("Creación");
        modeloTabla.addColumn("Eliminar");

        tablaEmpleados.getColumnModel().getColumn(modeloTabla.findColumn("Eliminar")).setCellRenderer(new RenderizadorBotonPersonalizado());

        actualizarTabla();
    }

    public void actualizarTabla() {
        modeloTabla.setRowCount(0);

        java.util.List<Empleado> empleados = Empleado.listarEstatico();

        for (Empleado empleado : empleados) {
            modeloTabla.addRow(new Object[]{
                    empleado.getIdEmpleado(),
                    empleado.getUsuario(),
                    empleado.getNombre(),
                    empleado.getApellido(),
                    empleado.getCarnet(),
                    empleado.getRol(),
                    empleado.getCreacion(),
                    "Eliminar"
            });
        }
    }

    private void agregarListeners() {
        tablaEmpleados.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaEmpleados.rowAtPoint(e.getPoint());
                int columna = tablaEmpleados.columnAtPoint(e.getPoint());

                if (columna == modeloTabla.findColumn("Eliminar")) {
                    String nombreEmpleado = modeloTabla.getValueAt(fila, modeloTabla.findColumn("Nombre")).toString();
                    int confirmacion = JOptionPane.showConfirmDialog(
                            Empleados.this,
                            "¿Está seguro de que quiere eliminar al empleado \"" + nombreEmpleado + "\"?",
                            "Eliminar Empleado",
                            JOptionPane.YES_NO_OPTION);

                    if (confirmacion == JOptionPane.YES_OPTION) {
                        eliminarEmpleado(fila);
                    }
                }
            }
        });
    }

    private void eliminarEmpleado(int fila) {
        int idEmpleado = obtenerIdEmpleado(fila);
        Empleado empleado = new Empleado();

        try {
            Boolean resultado = empleado.borrar(idEmpleado);
            if (resultado != null && resultado) {
                JOptionPane.showMessageDialog(
                        this,
                        "El empleado se eliminó correctamente.",
                        "Empleado Eliminado",
                        JOptionPane.INFORMATION_MESSAGE);
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Error al eliminar el empleado. Por favor verifique la conexión a la base de datos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error inesperado al eliminar el empleado.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private int obtenerIdEmpleado(int fila) {
        return (Integer) modeloTabla.getValueAt(fila, 0);
    }
}
