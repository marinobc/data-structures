package Vista;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

import Util.EmpleadoActual;

public class Menu extends JPanel implements Navegador {

    private static final long serialVersionUID = 1L;

    private CardLayout layoutTarjeta;
    private JPanel panelTarjeta;

    private Marco marcoPrincipal;
    private Ventas panelVentas;
    private Inventario panelInventario;
    private Historico panelHistorico;
    private Empleados panelEmpleados;
    private Clientes panelClientes;
    private InicioSesion panelInicioSesion;
    private RegistroProducto panelRegistroProducto;
    private RegistroCliente panelRegistroCliente;
    private RegistroEmpleado panelRegistroEmpleado;
    private VentasRealizadas panelVentasRealizadas;

    private JLabel etiquetaAlerta;

    public Menu(Marco marcoPrincipal) {
        this.marcoPrincipal = marcoPrincipal;
        setBorder(new EmptyBorder(5, 5, 5, 5));
        GridBagLayout diseño = new GridBagLayout();
        diseño.rowWeights = new double[]{1.0};
        setLayout(diseño);

        PanelRedondeado panelMenu = new PanelRedondeado(10, new Color(0, 50, 73));
        GridBagConstraints restriccionesPanelMenu = new GridBagConstraints();
        restriccionesPanelMenu.fill = GridBagConstraints.BOTH;
        restriccionesPanelMenu.gridx = 0;
        restriccionesPanelMenu.gridy = 0;
        restriccionesPanelMenu.weightx = 0.30;
        restriccionesPanelMenu.weighty = 1.0;
        add(panelMenu, restriccionesPanelMenu);
        panelMenu.setLayout(new GridLayout(11, 1, 0, 0));

        Component espaciadoSuperior = Box.createRigidArea(new Dimension(20, 20));
        panelMenu.add(espaciadoSuperior);

        JLabel etiquetaBienvenida = new JLabel("Bienvenido");
        etiquetaBienvenida.setFont(new Font("Open Sans", Font.BOLD, 20));
        etiquetaBienvenida.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaBienvenida.setForeground(new Color(255, 255, 255));
        panelMenu.add(etiquetaBienvenida);

        JLabel etiquetaUsuario = new JLabel("");
        etiquetaUsuario.setText(EmpleadoActual.getEmpleado().getUsuario());
        etiquetaUsuario.setVerticalAlignment(SwingConstants.TOP);
        etiquetaUsuario.setFont(new Font("Open Sans", Font.BOLD, 20));
        etiquetaUsuario.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaUsuario.setForeground(new Color(255, 255, 255));
        panelMenu.add(etiquetaUsuario);

        panelTarjeta = new JPanel();
        layoutTarjeta = new CardLayout();
        panelTarjeta.setLayout(layoutTarjeta);

        GridBagConstraints restriccionesPanelTarjeta = new GridBagConstraints();
        restriccionesPanelTarjeta.fill = GridBagConstraints.BOTH;
        restriccionesPanelTarjeta.gridx = 1;
        restriccionesPanelTarjeta.gridy = 0;
        restriccionesPanelTarjeta.weightx = 0.70;
        restriccionesPanelTarjeta.weighty = 1.0;
        add(panelTarjeta, restriccionesPanelTarjeta);

        configurarBotonesNavegacion(panelMenu);

        etiquetaAlerta = new JLabel("");
        etiquetaAlerta.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaAlerta.setForeground(Color.WHITE);
        etiquetaAlerta.setFont(new Font("Open Sans", Font.BOLD, 20));
        etiquetaAlerta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                verificarExistenciaBaja();
            }
        });
        panelMenu.add(etiquetaAlerta);

        JButton botonCerrarSesion = crearBotonCerrarSesion();
        panelMenu.add(botonCerrarSesion);

        cambiarTarjeta("Ventas");

        verificarExistenciaBaja();
    }

    private void verificarExistenciaBaja() {
        boolean existeExistenciaBaja = Bl.Inventario.revisarStock();

        if (existeExistenciaBaja) {
            etiquetaAlerta.setText("Stock Bajo");
        } else {
            etiquetaAlerta.setText("");
        }
    }

    private void configurarBotonesNavegacion(JPanel panelMenu) {
        String[] nombresBotones = {"Ventas", "Inventario", "Clientes", "Historico", "Empleados"};
        for (String nombreBoton : nombresBotones) {
            JButton boton = new JButton(nombreBoton);
            configurarBoton(boton, nombreBoton);
            panelMenu.add(boton);
        }
    }

    private void configurarBoton(JButton boton, String nombrePanel) {
        boton.setForeground(new Color(0, 0, 0));
        boton.setBackground(new Color(238, 240, 242));
        boton.setBorderPainted(false);
        boton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cambiarTarjeta(nombrePanel);
            }
        });
    }

    private JButton crearBotonCerrarSesion() {
        JButton botonCerrarSesion = new JButton("Cerrar Sesión");
        botonCerrarSesion.setForeground(new Color(255, 255, 255));
        botonCerrarSesion.setBackground(new Color(251, 54, 64));
        botonCerrarSesion.setBorderPainted(false);

        botonCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirmar = JOptionPane.showConfirmDialog(Menu.this, "¿Estás seguro de que quieres cerrar sesión?", "Cerrar Sesión", JOptionPane.YES_NO_OPTION);

                if (confirmar == JOptionPane.YES_OPTION) {
                    Marco marcoPrincipal = (Marco) SwingUtilities.getWindowAncestor(Menu.this);
                    marcoPrincipal.cerrarSesion();
                }
            }
        });

        return botonCerrarSesion;
    }

    @Override
    public void cambiarTarjeta(String nombreTarjeta) {
        switch (nombreTarjeta) {
            case "Ventas":
                if (panelVentas == null) {
                    panelVentas = new Ventas();
                    panelVentas.setNavigator(this);
                    panelTarjeta.add(panelVentas, "Ventas");
                } else {
                    panelVentas.actualizarTabla();
                }
                break;
            case "Inventario":
                if (panelInventario == null) {
                    panelInventario = new Inventario();
                    panelInventario.setNavigator(this);  // Configurar navegador si es necesario
                    panelTarjeta.add(panelInventario, "Inventario");
                } else {
                    panelInventario.actualizarTabla();
                }
                break;
            case "Historico":
                if (panelHistorico == null) {
                    panelHistorico = new Historico();
                    panelHistorico.setNavigator(this);
                    panelTarjeta.add(panelHistorico, "Historico");
                } else {
                    panelHistorico.actualizarTabla();
                }
                break;
            case "Clientes":
                if (panelClientes == null) {
                    panelClientes = new Clientes();
                    panelClientes.setNavigator(this);
                    panelTarjeta.add(panelClientes, "Clientes");
                } else {
                    panelClientes.actualizarTabla();
                }
                break;
            case "Empleados":
                if (panelEmpleados == null) {
                    panelEmpleados = new Empleados();
                    panelEmpleados.setNavigator(this);
                    panelTarjeta.add(panelEmpleados, "Empleados");
                } else {
                    panelEmpleados.actualizarTabla();
                }
                break;
            case "Login":
                if (panelInicioSesion == null) {
                    panelInicioSesion = new InicioSesion(marcoPrincipal);
                    panelTarjeta.add(panelInicioSesion, "Login");
                    EmpleadoActual.setEmpleado(null);
                } else {
                    EmpleadoActual.setEmpleado(null);
                }
                break;
            case "RegistroProducto":
                if (panelRegistroProducto == null) {
                    panelRegistroProducto = new RegistroProducto();
                    panelRegistroProducto.setNavigator(this);
                    panelTarjeta.add(panelRegistroProducto, "RegistroProducto");
                }
                break;
            case "RegistroCliente":
                if (panelRegistroCliente == null) {
                    panelRegistroCliente = new RegistroCliente();
                    panelRegistroCliente.setNavigator(this);
                    panelTarjeta.add(panelRegistroCliente, "RegistroCliente");
                }
                break;
            case "RegistroEmpleado":
                if (panelRegistroEmpleado == null) {
                    panelRegistroEmpleado = new RegistroEmpleado();
                    panelRegistroEmpleado.setNavigator(this);
                    panelTarjeta.add(panelRegistroEmpleado, "RegistroEmpleado");
                }
                break;
            case "VentasRealizadas":
                if (panelVentasRealizadas == null) {
                    panelVentasRealizadas = new VentasRealizadas();
                    panelVentasRealizadas.setNavigator(this);
                    panelTarjeta.add(panelVentasRealizadas, "VentasRealizadas");
                }
                break;
        }
        layoutTarjeta.show(panelTarjeta, nombreTarjeta);
    }

    public void actualizarTabla(String nombreTarjeta) {
        JPanel panel = null;
        switch (nombreTarjeta) {
            case "Clientes":
                panel = panelClientes;
                break;
            case "Empleados":
                panel = panelEmpleados;
                break;
            case "Inventario":
                panel = panelInventario;
                break;
            case "Historico":
                panel = panelHistorico;
                break;
            case "Ventas":
                panel = panelVentas;
                break;
        }
    }
}
