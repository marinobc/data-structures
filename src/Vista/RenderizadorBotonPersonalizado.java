package Vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class RenderizadorBotonPersonalizado extends DefaultTableCellRenderer {
    private static final Color COLOR_ELIMINAR = new Color(251, 54, 64);
    private JButton boton = new JButton();
    private ImageIcon iconoEliminar;

    public RenderizadorBotonPersonalizado() {
        boton.setOpaque(true);
        boton.setForeground(Color.WHITE);

        iconoEliminar = redimensionarIcono("img/eliminar.png", 20, 20);
    }

    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean isSelected, boolean hasFocus, int fila, int columna) {
        if ("Eliminar".equals(valor)) {
            configurarBoton("Eliminar", iconoEliminar, COLOR_ELIMINAR);
        } else {
            configurarBoton("", null, tabla.getBackground());
        }
        return boton;
    }

    private void configurarBoton(String texto, ImageIcon icono, Color fondo) {
        boton.setText(texto);
        boton.setIcon(icono);
        boton.setBackground(fondo);
    }

    private ImageIcon redimensionarIcono(String ruta, int ancho, int alto) {
        ImageIcon icono = new ImageIcon(getClass().getResource(ruta));
        Image img = icono.getImage();
        Image imagenRedimensionada = img.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        return new ImageIcon(imagenRedimensionada);
    }
}
