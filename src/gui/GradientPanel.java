package gui;

import javax.swing.*;
import java.awt.*;

public class GradientPanel extends JPanel {
    private Color startColor = new Color(25, 25, 112); // Midnight Blue
    private Color endColor = new Color(75, 0, 130);   // Indigo

    public GradientPanel() {
        setOpaque(false);
    }

    public GradientPanel(Color start, Color end) {
        this.startColor = start;
        this.endColor = end;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        int w = getWidth();
        int h = getHeight();
        GradientPaint gradient = new GradientPaint(0, 0, startColor, w, h, endColor);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, w, h);
    }
}