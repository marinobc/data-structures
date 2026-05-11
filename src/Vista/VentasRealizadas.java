package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import Bl.Venta;
import Bl.VentaDetalle;

public class VentasRealizadas extends JPanel {
    private static final long serialVersionUID = 1L;
    private JPanel panelCentro;
    private JScrollPane desplazamientoProductos;
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    private JPanel panelAbajo;
    private JButton btnAtras;
    private Navegador navegador;

    public VentasRealizadas() {
        inicializarComponentes();
        configurarDiseño();
        inicializarEscuchadores();
        inicializarTabla();
        actualizarTabla();
    }

    public void setNavigator(Navegador navegador) {
        this.navegador = navegador;
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(0, 0));

        panelCentro = new JPanel();
        add(panelCentro, BorderLayout.CENTER);

        desplazamientoProductos = new JScrollPane();
        tablaProductos = new JTable();
        tablaProductos.setEnabled(false);
        modeloTabla = new DefaultTableModel();
        tablaProductos.setModel(modeloTabla);
        tablaProductos.setRowHeight(35);
        desplazamientoProductos.setViewportView(tablaProductos);

        panelAbajo = new PanelRedondeado(10, new Color(88, 119, 146));
        add(panelAbajo, BorderLayout.SOUTH);

        btnAtras = new JButton("Ir Atrás");
        btnAtras.setFont(new Font("Open Sans", Font.BOLD, 14));
        btnAtras.setForeground(new Color(255, 255, 255));
        btnAtras.setBackground(new Color(6, 186, 99));
        btnAtras.setBorderPainted(false);
    }

    private void configurarDiseño() {
        panelCentro.setLayout(new BoxLayout(panelCentro, BoxLayout.X_AXIS));
        panelCentro.add(desplazamientoProductos);

        panelAbajo.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        panelAbajo.add(btnAtras);
    }

    private void inicializarEscuchadores() {
        btnAtras.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int respuesta = JOptionPane.showConfirmDialog(null, "¿Está seguro de que desea ir atrás?", "Confirmación", JOptionPane.YES_NO_OPTION);
                if (respuesta == JOptionPane.YES_OPTION) {
                    if (navegador != null) {
                        navegador.cambiarTarjeta("Ventas");
                        ((Menu) navegador).actualizarTabla("Ventas");
                    }
                }
            }
        });
    }

    private void inicializarTabla() {
        modeloTabla.addColumn("ID Venta");
        modeloTabla.addColumn("Modelo");
        modeloTabla.addColumn("Cantidad");
        modeloTabla.addColumn("Precio Unitario");
        modeloTabla.addColumn("Precio Total");
        modeloTabla.addColumn("Fecha");
        modeloTabla.addColumn("Carnet Cliente");
        modeloTabla.addColumn("Alias Empleado");
    }

    public void actualizarTabla() {
        modeloTabla.setRowCount(0);

        Venta venta = new Venta();
        ArrayList<VentaDetalle> detallesVenta = (ArrayList<VentaDetalle>) venta.listar();

        for (VentaDetalle detalle : detallesVenta) {
            modeloTabla.addRow(new Object[]{
                    detalle.getIdVenta(),
                    detalle.getModelo(),
                    detalle.getCantidad(),
                    detalle.getPrecioUnitario(),
                    detalle.getPrecioTotal(),
                    detalle.getFecha(),
                    detalle.getCarnet(),
                    detalle.getAlias()
            });
        }
    }
}
