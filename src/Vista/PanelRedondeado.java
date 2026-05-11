package Vista;

import javax.swing.*;
import java.awt.*;

public class PanelRedondeado extends JPanel {

    private Color colorFondo;
    private int radioEsquinas;

    public PanelRedondeado(int radio, Color colorFondo) {
        super();
        radioEsquinas = radio;
        this.colorFondo = colorFondo;
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D graphics = (Graphics2D) g;
        graphics.setColor(colorFondo);
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radioEsquinas, radioEsquinas);
    }
}
