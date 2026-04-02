package com.onlineblogging.onlinebloggingsystems.ui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.util.Random;

public class PastelTheme {

    private static final Color[] PASTELS = {
            new Color(209, 224, 255), // pastel blue
            new Color(219, 234, 211), // pastel green
            new Color(255, 220, 210), // pastel peach
            new Color(235, 215, 255), // pastel purple
            new Color(255, 228, 196), // pastel beige
            new Color(255, 204, 229), // pastel pink
            new Color(210, 230, 230)  // pastel cyan
    };

    private static final Random rand = new Random();

    public static void apply() {

        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        UIManager.put("Label.font", font);
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
        UIManager.put("TextField.font", font);
        UIManager.put("TextArea.font", font);
        UIManager.put("Table.font", font);

        UIManager.put("Panel.background", new Color(250, 250, 252));

        UIManager.put("ButtonUI", PastelButtonUI.class.getName());
    }

    public static class PastelButtonUI extends BasicButtonUI {

        private Color color;

        @Override
        public void installUI(JComponent c) {
            super.installUI(c);

            AbstractButton b = (AbstractButton) c;

            color = PASTELS[rand.nextInt(PASTELS.length)];

            b.setOpaque(false);
            b.setFocusPainted(false);
            b.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        public void paint(Graphics g, JComponent c) {

            AbstractButton b = (AbstractButton) c;

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(color);

            g2.fillRoundRect(
                    0,
                    0,
                    c.getWidth(),
                    c.getHeight(),
                    30,
                    30
            );

            g2.dispose();

            super.paint(g, c);
        }
    }
}