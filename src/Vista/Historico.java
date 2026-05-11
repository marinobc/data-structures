package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import Bl.Inventario;

public class Historico extends JPanel {

    private static final long serialVersionUID = 1L;
    private JPanel panelControl;
    private JTable tablaProductos;
    private DefaultTableModel modelo;

    public Historico() {
        setLayout(new BorderLayout(0, 0));
        
        panelControl = new PanelRedondeado(10, new Color(238, 240, 242));
        add(panelControl, BorderLayout.NORTH);
        panelControl.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        
        JLabel lblTitulo = new JLabel("Histórico");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setFont(new Font("Open Sans", Font.BOLD, 20));
        panelControl.add(lblTitulo);
        
        JPanel panel = new JPanel();
        add(panel, BorderLayout.CENTER);
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        JScrollPane sPProductos = new JScrollPane();
        panel.add(sPProductos);

        tablaProductos = new JTable();
        tablaProductos.setRowHeight(35);
        tablaProductos.setShowHorizontalLines(false);
        tablaProductos.setShowGrid(false);
        tablaProductos.setShowVerticalLines(false);
        tablaProductos.setRowSelectionAllowed(true);
        tablaProductos.setFillsViewportHeight(true);
        modelo = new DefaultTableModel();
        tablaProductos.setModel(modelo);
        sPProductos.setViewportView(tablaProductos);

        inicializarTabla();
    }
    
    public void setNavigator(Navegador navegador) {
    }
    
    private void inicializarTabla() {
        modelo.addColumn("ID");
        modelo.addColumn("Acción");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Descripción");
        modelo.addColumn("Fecha");
        modelo.addColumn("Modelo Producto");
        modelo.addColumn("Nombre Empleado");
        
        actualizarTabla();
    }

    public void actualizarTabla() {
        modelo.setRowCount(0);
        
        List<Inventario> historicos = new Inventario().listar();

        for (Inventario inventario : historicos) {
            modelo.addRow(new Object[]{
                    inventario.getIdInventario(),
                    inventario.getAccion(),
                    inventario.getCantidad(),
                    inventario.getDescripcion(),
                    inventario.getFecha(),
                    inventario.getModeloProducto(),
                    inventario.getNombreEmpleado(),
            });
        }
    }
}
