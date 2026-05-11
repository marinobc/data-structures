package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import Bl.Empleado;
import Util.EmpleadoActual;

public class InicioSesion extends FondoPanel {
    private static final long serialVersionUID = 1L;
    private JTextField campoUsuario;
    private JPasswordField campoContrasena;
    private JButton botonIniciarSesion;
    private PanelRedondeado panelInterno;
    private JLabel etiquetaTitulo;
    private int intentos = 0;
    private static final int MAX_INTENTOS = 3;

    public InicioSesion(Marco marco) {
        super("img/fondo.jpg");
        EmpleadoActual.setEmpleado(null);
        initComponents();
        initLayout();
        initListeners();
    }

    private void initComponents() {
        panelInterno = new PanelRedondeado(40, new Color(0, 50, 73));
        panelInterno.setBorder(null);

        etiquetaTitulo = new JLabel("Inicio Sesión");
        etiquetaTitulo.setFont(new Font("Open Sans", Font.BOLD, 30));
        etiquetaTitulo.setForeground(new Color(255, 255, 255));

        campoUsuario = new JTextField(10);
        campoUsuario.setHorizontalAlignment(SwingConstants.CENTER);
        campoUsuario.setFont(new Font("Open Sans", Font.PLAIN, 15));

        campoContrasena = new JPasswordField(10);
        campoContrasena.setHorizontalAlignment(SwingConstants.CENTER);
        campoContrasena.setEchoChar('*');
        campoContrasena.setFont(new Font("Open Sans", Font.PLAIN, 15));

        botonIniciarSesion = new JButton("Iniciar Sesión");
        botonIniciarSesion.setFont(new Font("Open Sans", Font.BOLD, 13));
    }

    private void initLayout() {
        GridBagLayout gridBagLayout = new GridBagLayout();
        setLayout(gridBagLayout);
        GridBagConstraints gbcPanelInterno = new GridBagConstraints();
        gbcPanelInterno.fill = GridBagConstraints.BOTH;
        gbcPanelInterno.gridx = 0;
        gbcPanelInterno.gridy = 0;
        gbcPanelInterno.anchor = GridBagConstraints.CENTER;
        gbcPanelInterno.insets = new Insets(10, 10, 10, 10);
        add(panelInterno, gbcPanelInterno);

        panelInterno.setLayout(new GridBagLayout());
        GridBagConstraints gbc;

        GridBagConstraints gbcEtiquetaTitulo = new GridBagConstraints();
        gbcEtiquetaTitulo.gridwidth = 2;
        gbcEtiquetaTitulo.gridx = 0;
        gbcEtiquetaTitulo.gridy = 0;
        gbcEtiquetaTitulo.insets = new Insets(0, 0, 5, 5);
        panelInterno.add(etiquetaTitulo, gbcEtiquetaTitulo);

        JLabel etiquetaUsuario = new JLabel("Usuario");
        etiquetaUsuario.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaUsuario.setForeground(Color.WHITE);
        etiquetaUsuario.setFont(new Font("Open Sans", Font.BOLD, 15));
        GridBagConstraints gbcEtiquetaUsuario = new GridBagConstraints();
        gbcEtiquetaUsuario.gridx = 0;
        gbcEtiquetaUsuario.gridy = 1;
        gbcEtiquetaUsuario.anchor = GridBagConstraints.EAST;
        gbcEtiquetaUsuario.insets = new Insets(10, 10, 10, 10);
        panelInterno.add(etiquetaUsuario, gbcEtiquetaUsuario);

        GridBagConstraints gbcCampoUsuario = new GridBagConstraints();
        gbcCampoUsuario.gridx = 1;
        gbcCampoUsuario.gridy = 1;
        gbcCampoUsuario.fill = GridBagConstraints.HORIZONTAL;
        gbcCampoUsuario.insets = new Insets(10, 10, 10, 10);
        panelInterno.add(campoUsuario, gbcCampoUsuario);

        JLabel etiquetaContrasena = new JLabel("Contraseña");
        etiquetaContrasena.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaContrasena.setForeground(Color.WHITE);
        etiquetaContrasena.setFont(new Font("Open Sans", Font.BOLD, 15));
        GridBagConstraints gbcEtiquetaContrasena = new GridBagConstraints();
        gbcEtiquetaContrasena.gridx = 0;
        gbcEtiquetaContrasena.gridy = 2;
        gbcEtiquetaContrasena.anchor = GridBagConstraints.EAST;
        gbcEtiquetaContrasena.insets = new Insets(10, 10, 10, 10);
        panelInterno.add(etiquetaContrasena, gbcEtiquetaContrasena);

        GridBagConstraints gbcCampoContrasena = new GridBagConstraints();
        gbcCampoContrasena.gridx = 1;
        gbcCampoContrasena.gridy = 2;
        gbcCampoContrasena.fill = GridBagConstraints.HORIZONTAL;
        gbcCampoContrasena.insets = new Insets(10, 10, 10, 10);
        panelInterno.add(campoContrasena, gbcCampoContrasena);

        gbc = new GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.insets = new Insets(10, 10, 10, 10);
        panelInterno.add(botonIniciarSesion, gbc);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double ancho = screenSize.getWidth() * 0.3;
        double alto = screenSize.getHeight() * 0.3;
        panelInterno.setPreferredSize(new Dimension((int) ancho, (int) alto));
    }

    private void initListeners() {
        botonIniciarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                intentarInicioSesion();
            }
        });
    }

    private void intentarInicioSesion() {
        String usuario = campoUsuario.getText();
        String contrasena = new String(campoContrasena.getPassword());

        try {
            Empleado empleadoValidado = Empleado.validarCredenciales(usuario, contrasena);
            if (empleadoValidado != null) {
                EmpleadoActual.setEmpleado(empleadoValidado);
                JOptionPane.showMessageDialog(null, "Acceso concedido");
                Marco marco = (Marco) SwingUtilities.getWindowAncestor(this);
                marco.iniciarMenu();
            } else {
                manejarIntentoFallido();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
        }
    }

    private void manejarIntentoFallido() {
        intentos++;
        if (intentos >= MAX_INTENTOS) {
            JOptionPane.showMessageDialog(null, "Número máximo de intentos alcanzado");
            System.exit(1);
        } else {
            JOptionPane.showMessageDialog(null,
                    "Usuario o contraseña incorrectos. Intentos restantes: " + (MAX_INTENTOS - intentos));
        }
    }
}
