package Vista;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import com.formdev.flatlaf.FlatIntelliJLaf;
import java.awt.Color;

public class Marco extends JFrame {

    private static final long serialVersionUID = 1L;
    private CardLayout administradorTarjetas;
    private JPanel panelTarjetas;
    private Menu menu;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(new FlatIntelliJLaf());
            } catch (Exception e) {
                System.err.println("No se pudo establecer el aspecto deseado: " + e.getMessage());
            }

            Marco frame = new Marco();
            frame.setVisible(true);
        });
    }

    public Marco() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 700));

        JPanel panelContenido = new JPanel();
        panelContenido.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(panelContenido);
        panelContenido.setLayout(new BorderLayout(0, 0));
        panelContenido.setBackground(new Color(238, 240, 242));

        administradorTarjetas = new CardLayout();
        panelTarjetas = new JPanel(administradorTarjetas);

        InicioSesion inicioSesion = new InicioSesion(this);
        panelTarjetas.add(inicioSesion, "InicioSesion");

        panelContenido.add(panelTarjetas, BorderLayout.CENTER);
        administradorTarjetas.show(panelTarjetas, "InicioSesion");
    }

    public Menu obtenerMenu() {
        return menu;
    }

    public void cambiarAPanelMenu() {
        administradorTarjetas.show(panelTarjetas, "Menu");
    }

    public void cambiarAPanelInicioSesion() {
        administradorTarjetas.show(panelTarjetas, "InicioSesion");
    }

    public void iniciarMenu() {
        menu = new Menu(this);
        panelTarjetas.add(menu, "Menu");
        cambiarAPanelMenu();
    }

    public void cerrarSesion() {
        panelTarjetas.remove(menu);
        cambiarAPanelInicioSesion();
    }
}
