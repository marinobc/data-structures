package Vista;

import javax.swing.*;
import Bl.Inventario;
import Bl.Producto;
import Util.EmpleadoActual;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.List;

public class RegistroProducto extends JPanel {

    private static final long serialVersionUID = 1L;
    private JComboBox<String> comboBoxMarca;
    private JComboBox<String> comboBoxCategoria;
    private Navegador navegador;

    public RegistroProducto() {
        setLayout(new BorderLayout(0, 0));

        PanelRedondeado panelInterno = new PanelRedondeado(40, new Color(0, 50, 73));
        panelInterno.setBorder(null);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double ancho = screenSize.getWidth() * 0.2;
        double alto = screenSize.getHeight() * 0.2;
        panelInterno.setPreferredSize(new Dimension((int) ancho, (int) alto));

        add(panelInterno);
        GridBagLayout layoutPanelInterno = new GridBagLayout();
        layoutPanelInterno.columnWidths = new int[] { 20, 80, 100, 80, 100, 20 };
        layoutPanelInterno.rowHeights = new int[] { 10, 30, 30, 30, 30, 30, 30, 10 };
        layoutPanelInterno.columnWeights = new double[] { 0.0, 0.0 };
        layoutPanelInterno.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 };
        panelInterno.setLayout(layoutPanelInterno);

        Component bordeSuperiorInterior = Box.createVerticalStrut(20);
        GridBagConstraints gbcBordeSuperiorInterior = new GridBagConstraints();
        gbcBordeSuperiorInterior.weighty = 0.3;
        gbcBordeSuperiorInterior.insets = new Insets(0, 0, 5, 5);
        gbcBordeSuperiorInterior.gridx = 1;
        gbcBordeSuperiorInterior.gridy = 0;
        panelInterno.add(bordeSuperiorInterior, gbcBordeSuperiorInterior);

        JLabel lblTituloPantalla = new JLabel("Registrar Producto");
        lblTituloPantalla.setFont(new Font("Open Sans", Font.BOLD, 30));
        lblTituloPantalla.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcLblTituloPantalla = new GridBagConstraints();
        gbcLblTituloPantalla.weighty = 0.2;
        gbcLblTituloPantalla.gridwidth = 4;
        gbcLblTituloPantalla.insets = new Insets(0, 0, 5, 5);
        gbcLblTituloPantalla.gridx = 1;
        gbcLblTituloPantalla.gridy = 1;
        panelInterno.add(lblTituloPantalla, gbcLblTituloPantalla);

        Component bordeInteriorIzquierdo = Box.createHorizontalStrut(20);
        GridBagConstraints gbcBordeInteriorIzquierdo = new GridBagConstraints();
        gbcBordeInteriorIzquierdo.weightx = 0.4;
        gbcBordeInteriorIzquierdo.insets = new Insets(0, 0, 5, 5);
        gbcBordeInteriorIzquierdo.gridx = 0;
        gbcBordeInteriorIzquierdo.gridy = 2;
        panelInterno.add(bordeInteriorIzquierdo, gbcBordeInteriorIzquierdo);

        JLabel lblNombre = new JLabel("Nombre");
        lblNombre.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcLblNombre = new GridBagConstraints();
        gbcLblNombre.weighty = 0.1;
        gbcLblNombre.insets = new Insets(0, 0, 5, 5);
        gbcLblNombre.gridx = 1;
        gbcLblNombre.gridy = 2;
        panelInterno.add(lblNombre, gbcLblNombre);

        JTextField textFieldNombre = new JTextField();
        GridBagConstraints gbcTextFieldNombre = new GridBagConstraints();
        gbcTextFieldNombre.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldNombre.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldNombre.gridx = 2;
        gbcTextFieldNombre.gridy = 2;
        panelInterno.add(textFieldNombre, gbcTextFieldNombre);

        JLabel lblModelo = new JLabel("Modelo");
        lblModelo.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcLblModelo = new GridBagConstraints();
        gbcLblModelo.insets = new Insets(0, 0, 5, 5);
        gbcLblModelo.gridx = 3;
        gbcLblModelo.gridy = 2;
        panelInterno.add(lblModelo, gbcLblModelo);

        JTextField textFieldModelo = new JTextField();
        GridBagConstraints gbcTextFieldModelo = new GridBagConstraints();
        gbcTextFieldModelo.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldModelo.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldModelo.gridx = 4;
        gbcTextFieldModelo.gridy = 2;
        panelInterno.add(textFieldModelo, gbcTextFieldModelo);

        Component bordeInteriorDerecho = Box.createHorizontalStrut(20);
        GridBagConstraints gbcBordeInteriorDerecho = new GridBagConstraints();
        gbcBordeInteriorDerecho.weightx = 0.4;
        gbcBordeInteriorDerecho.insets = new Insets(0, 0, 5, 0);
        gbcBordeInteriorDerecho.gridx = 5;
        gbcBordeInteriorDerecho.gridy = 2;
        panelInterno.add(bordeInteriorDerecho, gbcBordeInteriorDerecho);

        JLabel lblDescripcion = new JLabel("Descripción");
        lblDescripcion.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcLblDescripcion = new GridBagConstraints();
        gbcLblDescripcion.weighty = 0.1;
        gbcLblDescripcion.insets = new Insets(0, 0, 5, 5);
        gbcLblDescripcion.gridx = 1;
        gbcLblDescripcion.gridy = 3;
        panelInterno.add(lblDescripcion, gbcLblDescripcion);

        JTextField textFieldDescripcion = new JTextField();
        GridBagConstraints gbcTextFieldDescripcion = new GridBagConstraints();
        gbcTextFieldDescripcion.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldDescripcion.gridwidth = 3;
        gbcTextFieldDescripcion.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldDescripcion.gridx = 2;
        gbcTextFieldDescripcion.gridy = 3;
        panelInterno.add(textFieldDescripcion, gbcTextFieldDescripcion);

        Component bordeSuperiorExterior = Box.createVerticalStrut(100);
        add(bordeSuperiorExterior, BorderLayout.NORTH);

        Component bordeInferiorExterior = Box.createVerticalStrut(100);
        add(bordeInferiorExterior, BorderLayout.SOUTH);

        Component bordeIzquierdoExterior = Box.createHorizontalStrut(100);
        add(bordeIzquierdoExterior, BorderLayout.WEST);

        Component bordeDerechoExterior = Box.createHorizontalStrut(100);
        add(bordeDerechoExterior, BorderLayout.EAST);

        JLabel lblMarca = new JLabel("Marca");
        lblMarca.setForeground(Color.WHITE);
        GridBagConstraints gbcLblMarca = new GridBagConstraints();
        gbcLblMarca.weighty = 0.1;
        gbcLblMarca.insets = new Insets(0, 0, 5, 5);
        gbcLblMarca.gridx = 1;
        gbcLblMarca.gridy = 4;
        panelInterno.add(lblMarca, gbcLblMarca);

        comboBoxMarca = new JComboBox<>();
        GridBagConstraints gbcComboBoxMarca = new GridBagConstraints();
        gbcComboBoxMarca.fill = GridBagConstraints.HORIZONTAL;
        gbcComboBoxMarca.insets = new Insets(0, 0, 5, 5);
        gbcComboBoxMarca.gridx = 2;
        gbcComboBoxMarca.gridy = 4;
        panelInterno.add(comboBoxMarca, gbcComboBoxMarca);

        JLabel lblCategoria = new JLabel("Categoría");
        lblCategoria.setForeground(Color.WHITE);
        GridBagConstraints gbcLblCategoria = new GridBagConstraints();
        gbcLblCategoria.insets = new Insets(0, 0, 5, 5);
        gbcLblCategoria.gridx = 3;
        gbcLblCategoria.gridy = 4;
        panelInterno.add(lblCategoria, gbcLblCategoria);

        comboBoxCategoria = new JComboBox<>();
        GridBagConstraints gbcComboBoxCategoria = new GridBagConstraints();
        gbcComboBoxCategoria.fill = GridBagConstraints.HORIZONTAL;
        gbcComboBoxCategoria.insets = new Insets(0, 0, 5, 5);
        gbcComboBoxCategoria.gridx = 4;
        gbcComboBoxCategoria.gridy = 4;
        panelInterno.add(comboBoxCategoria, gbcComboBoxCategoria);

        JLabel lblPrecio = new JLabel("Precio");
        lblPrecio.setForeground(Color.WHITE);
        GridBagConstraints gbcLblPrecio = new GridBagConstraints();
        gbcLblPrecio.weighty = 0.1;
        gbcLblPrecio.insets = new Insets(0, 0, 5, 5);
        gbcLblPrecio.gridx = 1;
        gbcLblPrecio.gridy = 5;
        panelInterno.add(lblPrecio, gbcLblPrecio);

        JTextField textFieldPrecio = new JTextField();
        GridBagConstraints gbcTextFieldPrecio = new GridBagConstraints();
        gbcTextFieldPrecio.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldPrecio.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldPrecio.gridx = 2;
        gbcTextFieldPrecio.gridy = 5;
        panelInterno.add(textFieldPrecio, gbcTextFieldPrecio);

        JLabel lblCantidad = new JLabel("Cantidad");
        lblCantidad.setForeground(Color.WHITE);
        GridBagConstraints gbcLblCantidad = new GridBagConstraints();
        gbcLblCantidad.insets = new Insets(0, 0, 5, 5);
        gbcLblCantidad.gridx = 3;
        gbcLblCantidad.gridy = 5;
        panelInterno.add(lblCantidad, gbcLblCantidad);

        JTextField textFieldCantidad = new JTextField();
        textFieldCantidad.setForeground(new Color(0, 0, 0));
        GridBagConstraints gbcTextFieldCantidad = new GridBagConstraints();
        gbcTextFieldCantidad.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldCantidad.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldCantidad.gridx = 4;
        gbcTextFieldCantidad.gridy = 5;
        panelInterno.add(textFieldCantidad, gbcTextFieldCantidad);

        JButton btnAtras = new JButton("Ir Atrás");
        btnAtras.setForeground(new Color(255, 255, 255));
        btnAtras.setBackground(new Color(251, 54, 64));
        btnAtras.setBorderPainted(false);
        btnAtras.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int respuesta = JOptionPane.showConfirmDialog(null, "¿Está seguro de que desea ir atrás?", "Confirmación", JOptionPane.YES_NO_OPTION);
                if (respuesta == JOptionPane.YES_OPTION) {
                    if (navegador != null) {
                        navegador.cambiarTarjeta("Inventario");
                        ((Menu) navegador).actualizarTabla("Inventario");
                    }

                    textFieldNombre.setText("");
                    textFieldModelo.setText("");
                    textFieldDescripcion.setText("");
                    comboBoxMarca.setSelectedIndex(0);
                    comboBoxCategoria.setSelectedIndex(0);
                    textFieldPrecio.setText("");
                    textFieldCantidad.setText("");
                }
            }
        });
        GridBagConstraints gbcBtnAtras = new GridBagConstraints();
        gbcBtnAtras.weighty = 0.1;
        gbcBtnAtras.insets = new Insets(0, 0, 5, 5);
        gbcBtnAtras.gridx = 1;
        gbcBtnAtras.gridy = 6;
        panelInterno.add(btnAtras, gbcBtnAtras);

        JButton btnRegistrar = new JButton("Registrar Producto");
        btnRegistrar.setForeground(new Color(255, 255, 255));
        btnRegistrar.setBackground(new Color(6, 186, 99));
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = textFieldNombre.getText();
                String modelo = textFieldModelo.getText();
                String descripcion = textFieldDescripcion.getText();
                String marca = (String) comboBoxMarca.getSelectedItem();
                String categoria = (String) comboBoxCategoria.getSelectedItem();
                double precio;
                int cantidad;
                int idEmpleado = EmpleadoActual.getEmpleado().getIdEmpleado();

                try {
                    precio = Double.parseDouble(textFieldPrecio.getText());
                    cantidad = Integer.parseInt(textFieldCantidad.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Error en el formato del precio o la cantidad");
                    return;
                }

                int idInventario = Inventario.crearInventario(cantidad); // Ajusta según tu implementación

                Producto producto = new Producto();
                int idMarca = producto.buscarIdMarca(marca);
                int idCategoria = producto.buscarIdCategoria(categoria);

                if (idMarca == -1 || idCategoria == -1) {
                    JOptionPane.showMessageDialog(null, "Marca o categoría no encontradas");
                    return;
                }

                int idProducto = producto.crearProducto(nombre, descripcion, modelo, precio, idInventario, idMarca, idCategoria);

                if (idProducto == -1) {
                    JOptionPane.showMessageDialog(null, "Error al crear el producto");
                    return;
                }

                System.out.println(idEmpleado);
                System.out.println(producto);
                boolean resultadoHistorico = Inventario.insertarInventarioHistorico("Creación", cantidad, "Creación de producto "+modelo, idProducto, idEmpleado); // Ajusta según tu implementación

                if (!resultadoHistorico) {
                    JOptionPane.showMessageDialog(null, "Error al actualizar el historial de inventario");
                    return;
                }

                JOptionPane.showMessageDialog(null, "Producto registrado con éxito");
                
                textFieldNombre.setText("");
                textFieldModelo.setText("");
                textFieldDescripcion.setText("");
                comboBoxMarca.setSelectedIndex(0);
                comboBoxCategoria.setSelectedIndex(0);
                textFieldPrecio.setText("");
                textFieldCantidad.setText("");
            }
        });

        GridBagConstraints gbcBtnRegistrar = new GridBagConstraints();
        gbcBtnRegistrar.weighty = 0.1;
        gbcBtnRegistrar.insets = new Insets(0, 0, 5, 5);
        gbcBtnRegistrar.gridx = 4;
        gbcBtnRegistrar.gridy = 6;
        panelInterno.add(btnRegistrar, gbcBtnRegistrar);

        Component bordeInferiorInterior = Box.createVerticalStrut(20);
        GridBagConstraints gbcBordeInferiorInterior = new GridBagConstraints();
        gbcBordeInferiorInterior.weighty = 0.3;
        gbcBordeInferiorInterior.insets = new Insets(0, 0, 0, 5);
        gbcBordeInferiorInterior.gridx = 1;
        gbcBordeInferiorInterior.gridy = 7;
        panelInterno.add(bordeInferiorInterior, gbcBordeInferiorInterior);

        cargarMarcas();
        cargarCategorias();
	    }
	
	    private void cargarMarcas() {
	        List<String> marcas = Producto.obtenerNombresDeMarcas();
	        for (String marca : marcas) {
	            comboBoxMarca.addItem(marca);
	        }
	    }
	
	    private void cargarCategorias() {
	        List<String> categorías = Producto.obtenerNombresDeCategorias();
	        for (String categoría : categorías) {
	            comboBoxCategoria.addItem(categoría);
	        }
	    }
	
	    public void setNavigator(Navegador navegador) {
	        this.navegador = navegador;
	    }
}
        
        		
