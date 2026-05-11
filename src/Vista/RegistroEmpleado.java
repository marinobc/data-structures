package Vista;

import javax.swing.*;
import Bl.Empleado;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RegistroEmpleado extends JPanel {

    private static final long serialVersionUID = 1L;
    private Navegador navegador;

    public RegistroEmpleado() {
        setLayout(new BorderLayout(0, 0));

        PanelRedondeado panelInterno = new PanelRedondeado(40, new Color(0, 50, 73));
        panelInterno.setBorder(null);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double ancho = screenSize.getWidth() * 0.2;
        double alto = screenSize.getHeight() * 0.2;
        panelInterno.setPreferredSize(new Dimension((int) ancho, (int) alto));

        add(panelInterno);
        GridBagLayout layoutPanelInterno = new GridBagLayout();
        layoutPanelInterno.columnWidths = new int[] {20, 80, 100, 80, 100, 20};
        layoutPanelInterno.rowHeights = new int[] {10, 30, 30, 30, 30, 30, 30, 10};
        layoutPanelInterno.columnWeights = new double[]{0.0, 0.0};
        layoutPanelInterno.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
        panelInterno.setLayout(layoutPanelInterno);

        Component bordeSuperiorInterior = Box.createVerticalStrut(20);
        GridBagConstraints gbcBordeSuperiorInterior = new GridBagConstraints();
        gbcBordeSuperiorInterior.weighty = 0.3;
        gbcBordeSuperiorInterior.insets = new Insets(0, 0, 5, 5);
        gbcBordeSuperiorInterior.gridx = 1;
        gbcBordeSuperiorInterior.gridy = 0;
        panelInterno.add(bordeSuperiorInterior, gbcBordeSuperiorInterior);

        JLabel lblTituloPantalla = new JLabel("Registrar Empleado");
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

        JLabel lblApellido = new JLabel("Apellido");
        lblApellido.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcLblApellido = new GridBagConstraints();
        gbcLblApellido.insets = new Insets(0, 0, 5, 5);
        gbcLblApellido.gridx = 3;
        gbcLblApellido.gridy = 2;
        panelInterno.add(lblApellido, gbcLblApellido);

        JTextField textFieldApellido = new JTextField();
        GridBagConstraints gbcTextFieldApellido = new GridBagConstraints();
        gbcTextFieldApellido.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldApellido.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldApellido.gridx = 4;
        gbcTextFieldApellido.gridy = 2;
        panelInterno.add(textFieldApellido, gbcTextFieldApellido);

        Component bordeInteriorDerecho = Box.createHorizontalStrut(20);
        GridBagConstraints gbcBordeInteriorDerecho = new GridBagConstraints();
        gbcBordeInteriorDerecho.weightx = 0.4;
        gbcBordeInteriorDerecho.insets = new Insets(0, 0, 5, 0);
        gbcBordeInteriorDerecho.gridx = 5;
        gbcBordeInteriorDerecho.gridy = 2;
        panelInterno.add(bordeInteriorDerecho, gbcBordeInteriorDerecho);

        JLabel lblCarnet = new JLabel("Carnet");
        lblCarnet.setForeground(new Color(255, 255, 255));
        GridBagConstraints gbcLblCarnet = new GridBagConstraints();
        gbcLblCarnet.weighty = 0.1;
        gbcLblCarnet.insets = new Insets(0, 0, 5, 5);
        gbcLblCarnet.gridx = 1;
        gbcLblCarnet.gridy = 3;
        panelInterno.add(lblCarnet, gbcLblCarnet);

        JTextField textFieldCarnet = new JTextField();
        GridBagConstraints gbcTextFieldCarnet = new GridBagConstraints();
        gbcTextFieldCarnet.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldCarnet.gridwidth = 3;
        gbcTextFieldCarnet.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldCarnet.gridx = 2;
        gbcTextFieldCarnet.gridy = 3;
        panelInterno.add(textFieldCarnet, gbcTextFieldCarnet);

        Component bordeSuperiorExterior = Box.createVerticalStrut(100);
        add(bordeSuperiorExterior, BorderLayout.NORTH);

        Component bordeInferiorExterior = Box.createVerticalStrut(100);
        add(bordeInferiorExterior, BorderLayout.SOUTH);

        Component bordeIzquierdoExterior = Box.createHorizontalStrut(100);
        add(bordeIzquierdoExterior, BorderLayout.WEST);

        Component bordeDerechoExterior = Box.createHorizontalStrut(100);
        add(bordeDerechoExterior, BorderLayout.EAST);

        JLabel lblUsuario = new JLabel("Usuario");
        lblUsuario.setForeground(Color.WHITE);
        GridBagConstraints gbcLblUsuario = new GridBagConstraints();
        gbcLblUsuario.weighty = 0.1;
        gbcLblUsuario.insets = new Insets(0, 0, 5, 5);
        gbcLblUsuario.gridx = 1;
        gbcLblUsuario.gridy = 4;
        panelInterno.add(lblUsuario, gbcLblUsuario);

        JTextField textFieldUsuario = new JTextField();
        GridBagConstraints gbcTextFieldUsuario = new GridBagConstraints();
        gbcTextFieldUsuario.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldUsuario.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldUsuario.gridx = 2;
        gbcTextFieldUsuario.gridy = 4;
        panelInterno.add(textFieldUsuario, gbcTextFieldUsuario);

        JLabel lblRol = new JLabel("Rol");
        lblRol.setForeground(Color.WHITE);
        GridBagConstraints gbcLblRol = new GridBagConstraints();
        gbcLblRol.insets = new Insets(0, 0, 5, 5);
        gbcLblRol.gridx = 3;
        gbcLblRol.gridy = 4;
        panelInterno.add(lblRol, gbcLblRol);

        JComboBox<String> comboRol = new JComboBox<String>();
        comboRol.setModel(new DefaultComboBoxModel(new String[] {"Vendedor", "Administrador"}));
        GridBagConstraints gbcComboRol = new GridBagConstraints();
        gbcComboRol.fill = GridBagConstraints.HORIZONTAL;
        gbcComboRol.insets = new Insets(0, 0, 5, 5);
        gbcComboRol.gridx = 4;
        gbcComboRol.gridy = 4;
        panelInterno.add(comboRol, gbcComboRol);

        JLabel lblContraseña = new JLabel("Contraseña");
        lblContraseña.setForeground(Color.WHITE);
        GridBagConstraints gbcLblContraseña = new GridBagConstraints();
        gbcLblContraseña.weighty = 0.1;
        gbcLblContraseña.insets = new Insets(0, 0, 5, 5);
        gbcLblContraseña.gridx = 1;
        gbcLblContraseña.gridy = 5;
        panelInterno.add(lblContraseña, gbcLblContraseña);

        JTextField textFieldContraseña = new JTextField();
        GridBagConstraints gbcTextFieldContraseña = new GridBagConstraints();
        gbcTextFieldContraseña.fill = GridBagConstraints.HORIZONTAL;
        gbcTextFieldContraseña.gridwidth = 3;
        gbcTextFieldContraseña.insets = new Insets(0, 0, 5, 5);
        gbcTextFieldContraseña.gridx = 2;
        gbcTextFieldContraseña.gridy = 5;
        panelInterno.add(textFieldContraseña, gbcTextFieldContraseña);

        JButton btnAtras = new JButton("Ir Atrás");
        btnAtras.setForeground(new Color(255, 255, 255));
        btnAtras.setBackground(new Color(251, 54, 64));
        btnAtras.setBorderPainted(false);
        btnAtras.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int respuesta = JOptionPane.showConfirmDialog(null, "¿Está seguro de que desea ir atrás?", "Confirmación", JOptionPane.YES_NO_OPTION);
                if (respuesta == JOptionPane.YES_OPTION) {
                    if (navegador != null) {
                        navegador.cambiarTarjeta("Empleados");
                        ((Menu) navegador).actualizarTabla("Empleados");
                    }

                    textFieldNombre.setText("");
                    textFieldApellido.setText("");
                    textFieldCarnet.setText("");
                    textFieldUsuario.setText("");
                    textFieldContraseña.setText("");
                    comboRol.setSelectedIndex(0);
                }
            }
        });
        GridBagConstraints gbcBtnAtras = new GridBagConstraints();
        gbcBtnAtras.weighty = 0.1;
        gbcBtnAtras.insets = new Insets(0, 0, 5, 5);
        gbcBtnAtras.gridx = 1;
        gbcBtnAtras.gridy = 6;
        panelInterno.add(btnAtras, gbcBtnAtras);

        JButton btnRegistrar = new JButton("Registrar Empleado");
        btnRegistrar.setForeground(new Color(255, 255, 255));
        btnRegistrar.setBackground(new Color(6, 186, 99));
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = textFieldNombre.getText();
                String apellido = textFieldApellido.getText();
                String carnet = textFieldCarnet.getText();
                String usuario = textFieldUsuario.getText();
                String contraseña = textFieldContraseña.getText();
                String rol = (String) comboRol.getSelectedItem(); // Obtener el rol seleccionado

                Empleado empleado = new Empleado();
                empleado.setNombre(nombre);
                empleado.setApellido(apellido);
                empleado.setCarnet(carnet);
                empleado.setUsuario(usuario);
                empleado.setContraseña(contraseña);
                empleado.setRol(rol);

                int filasAfectadas = empleado.añadir();

                if (filasAfectadas > 0) {
                    JOptionPane.showMessageDialog(null, "Empleado registrado exitosamente.");

                    textFieldNombre.setText("");
                    textFieldApellido.setText("");
                    textFieldCarnet.setText("");
                    textFieldUsuario.setText("");
                    textFieldContraseña.setText("");
                    comboRol.setSelectedIndex(0);
                } else if (filasAfectadas == -1) {
                    JOptionPane.showMessageDialog(null, "Error: Nombre de usuario ya utilizado.");
                } else {
                    JOptionPane.showMessageDialog(null, "Error al registrar empleado.");
                }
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
    }

    public void setNavigator(Navegador navegador) {
        this.navegador = navegador;
    }
}
