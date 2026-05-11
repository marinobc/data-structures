package Vista;

import javax.swing.*;
import Bl.Cliente;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RegistroCliente extends JPanel {

    private static final long serialVersionUID = 1L;
    private Navegador navegador;

    public RegistroCliente() {
        setLayout(new BorderLayout(0, 0));

        PanelRedondeado panelInterno = new PanelRedondeado(40, new Color(0, 50, 73)); // 30 es el radio de las esquinas redondeadas
        panelInterno.setBorder(null);

        add(panelInterno);
        GridBagLayout gblPanelInterno = new GridBagLayout();
        gblPanelInterno.columnWidths = new int[] {20, 80, 100, 80, 100, 20};
        gblPanelInterno.rowHeights = new int[] {10, 30, 30, 30, 30, 10};
        gblPanelInterno.columnWeights = new double[]{0.0, 0.0};
        gblPanelInterno.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
        panelInterno.setLayout(gblPanelInterno);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double ancho = screenSize.getWidth() * 0.2;
        double alto = screenSize.getHeight() * 0.2;
        panelInterno.setPreferredSize(new Dimension((int) ancho, (int) alto));

        Component bordeSuperiorInterior = Box.createVerticalStrut(20);
        GridBagConstraints gbcBordeSuperiorInterior = new GridBagConstraints();
        gbcBordeSuperiorInterior.weighty = 0.3;
        gbcBordeSuperiorInterior.insets = new Insets(0, 0, 5, 5);
        gbcBordeSuperiorInterior.gridx = 1;
        gbcBordeSuperiorInterior.gridy = 0;
        panelInterno.add(bordeSuperiorInterior, gbcBordeSuperiorInterior);

        JLabel etiquetaTituloPantalla = new JLabel("Registrar Cliente");
        etiquetaTituloPantalla.setFont(new Font("Open Sans", Font.BOLD, 30));
        etiquetaTituloPantalla.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcEtiquetaTituloPantalla = new GridBagConstraints();
        gbcEtiquetaTituloPantalla.weighty = 0.2;
        gbcEtiquetaTituloPantalla.gridwidth = 4;
        gbcEtiquetaTituloPantalla.insets = new Insets(0, 0, 5, 5);
        gbcEtiquetaTituloPantalla.gridx = 1;
        gbcEtiquetaTituloPantalla.gridy = 1;
        panelInterno.add(etiquetaTituloPantalla, gbcEtiquetaTituloPantalla);

        Component bordeInteriorIzquierdo = Box.createHorizontalStrut(20);
        GridBagConstraints gbcBordeInteriorIzquierdo = new GridBagConstraints();
        gbcBordeInteriorIzquierdo.weightx = 0.4;
        gbcBordeInteriorIzquierdo.insets = new Insets(0, 0, 5, 5);
        gbcBordeInteriorIzquierdo.gridx = 0;
        gbcBordeInteriorIzquierdo.gridy = 2;
        panelInterno.add(bordeInteriorIzquierdo, gbcBordeInteriorIzquierdo);

        JLabel etiquetaNombre = new JLabel("Nombre");
        etiquetaNombre.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcEtiquetaNombre = new GridBagConstraints();
        gbcEtiquetaNombre.insets = new Insets(0, 0, 5, 5);
        gbcEtiquetaNombre.gridx = 1;
        gbcEtiquetaNombre.gridy = 2;
        panelInterno.add(etiquetaNombre, gbcEtiquetaNombre);

        JTextField campoTextoNombre = new JTextField();
        GridBagConstraints gbcCampoTextoNombre = new GridBagConstraints();
        gbcCampoTextoNombre.fill = GridBagConstraints.HORIZONTAL;
        gbcCampoTextoNombre.insets = new Insets(0, 0, 5, 5);
        gbcCampoTextoNombre.gridx = 2;
        gbcCampoTextoNombre.gridy = 2;
        panelInterno.add(campoTextoNombre, gbcCampoTextoNombre);

        JLabel etiquetaApellido = new JLabel("Apellido");
        etiquetaApellido.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcEtiquetaApellido = new GridBagConstraints();
        gbcEtiquetaApellido.insets = new Insets(0, 0, 5, 5);
        gbcEtiquetaApellido.gridx = 3;
        gbcEtiquetaApellido.gridy = 2;
        panelInterno.add(etiquetaApellido, gbcEtiquetaApellido);

        JTextField campoTextoApellido = new JTextField();
        GridBagConstraints gbcCampoTextoApellido = new GridBagConstraints();
        gbcCampoTextoApellido.fill = GridBagConstraints.HORIZONTAL;
        gbcCampoTextoApellido.insets = new Insets(0, 0, 5, 5);
        gbcCampoTextoApellido.gridx = 4;
        gbcCampoTextoApellido.gridy = 2;
        panelInterno.add(campoTextoApellido, gbcCampoTextoApellido);

        Component bordeInteriorDerecho = Box.createHorizontalStrut(20);
        GridBagConstraints gbcBordeInteriorDerecho = new GridBagConstraints();
        gbcBordeInteriorDerecho.weightx = 0.4;
        gbcBordeInteriorDerecho.insets = new Insets(0, 0, 5, 0);
        gbcBordeInteriorDerecho.gridx = 5;
        gbcBordeInteriorDerecho.gridy = 2;
        panelInterno.add(bordeInteriorDerecho, gbcBordeInteriorDerecho);

        JLabel etiquetaCarnet = new JLabel("Carnet");
        etiquetaCarnet.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcEtiquetaCarnet = new GridBagConstraints();
        gbcEtiquetaCarnet.insets = new Insets(0, 0, 5, 5);
        gbcEtiquetaCarnet.gridx = 1;
        gbcEtiquetaCarnet.gridy = 3;
        panelInterno.add(etiquetaCarnet, gbcEtiquetaCarnet);

        JTextField campoTextoCarnet = new JTextField();
        GridBagConstraints gbcCampoTextoCarnet = new GridBagConstraints();
        gbcCampoTextoCarnet.fill = GridBagConstraints.HORIZONTAL;
        gbcCampoTextoCarnet.gridwidth = 3;
        gbcCampoTextoCarnet.insets = new Insets(0, 0, 5, 5);
        gbcCampoTextoCarnet.gridx = 2;
        gbcCampoTextoCarnet.gridy = 3;
        panelInterno.add(campoTextoCarnet, gbcCampoTextoCarnet);

        Component bordeSuperiorExterior = Box.createVerticalStrut(100);
        add(bordeSuperiorExterior, BorderLayout.NORTH);

        Component bordeInferiorExterior = Box.createVerticalStrut(100);
        add(bordeInferiorExterior, BorderLayout.SOUTH);

        Component bordeIzquierdoExterior = Box.createHorizontalStrut(100);
        add(bordeIzquierdoExterior, BorderLayout.WEST);

        Component bordeDerechoExterior = Box.createHorizontalStrut(100);
        add(bordeDerechoExterior, BorderLayout.EAST);

        JButton botonAtras = new JButton("Ir Atrás");
        botonAtras.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int respuesta = JOptionPane.showConfirmDialog(null, "¿Está seguro de que desea ir atrás?", "Confirmación", JOptionPane.YES_NO_OPTION);
                if (respuesta == JOptionPane.YES_OPTION) {
                    if (navegador != null) {
                        navegador.cambiarTarjeta("Clientes");
                        ((Menu) navegador).actualizarTabla("Clientes");
                    }
                }
            }
        });
        botonAtras.setForeground(new Color(255, 255, 255));
        botonAtras.setBackground(new Color(251, 54, 64));
        botonAtras.setBorderPainted(false);
        GridBagConstraints gbcBotonAtras = new GridBagConstraints();
        gbcBotonAtras.weighty = 0.1;
        gbcBotonAtras.insets = new Insets(0, 0, 5, 5);
        gbcBotonAtras.gridx = 1;
        gbcBotonAtras.gridy = 4;
        panelInterno.add(botonAtras, gbcBotonAtras);

        JButton botonRegistrar = new JButton("Registrar Cliente");
        botonRegistrar.setForeground(new Color(255, 255, 255));
        botonRegistrar.setBackground(new Color(6, 186, 99));
        botonRegistrar.setBorderPainted(false);
        botonRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = campoTextoNombre.getText();
                String apellido = campoTextoApellido.getText();
                String carnet = campoTextoCarnet.getText();

                Cliente cliente = new Cliente();
                cliente.setNombre(nombre);
                cliente.setApellido(apellido);
                cliente.setCarnet(carnet);

                int filasAfectadas = cliente.añadir();

                if (filasAfectadas > 0) {
                    JOptionPane.showMessageDialog(null, "Cliente registrado exitosamente.");

                    campoTextoNombre.setText("");
                    campoTextoApellido.setText("");
                    campoTextoCarnet.setText("");
                } else if (filasAfectadas == -1) {
                    JOptionPane.showMessageDialog(null, "Error: Carnet de cliente ya registrado.");
                } else {
                    JOptionPane.showMessageDialog(null, "Error al registrar cliente.");
                }
            }
        });

        GridBagConstraints gbcBotonRegistrar = new GridBagConstraints();
        gbcBotonRegistrar.insets = new Insets(0, 0, 5, 5);
        gbcBotonRegistrar.gridx = 4;
        gbcBotonRegistrar.gridy = 4;
        panelInterno.add(botonRegistrar, gbcBotonRegistrar);

        Component bordeInferiorInterior = Box.createVerticalStrut(20);
        GridBagConstraints gbcBordeInferiorInterior = new GridBagConstraints();
        gbcBordeInferiorInterior.weighty = 0.3;
        gbcBordeInferiorInterior.insets = new Insets(0, 0, 0, 5);
        gbcBordeInferiorInterior.gridx = 1;
        gbcBordeInferiorInterior.gridy = 5;
        panelInterno.add(bordeInferiorInterior, gbcBordeInferiorInterior);
    }

    public void setNavigator(Navegador navegador) {
        this.navegador = navegador;
    }
}
