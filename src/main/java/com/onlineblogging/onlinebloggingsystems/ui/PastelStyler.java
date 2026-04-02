package com.onlineblogging.onlinebloggingsystems.ui;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class PastelStyler {

    private static final Color[] pastel = {
            new Color(209,224,255),
            new Color(255,204,229),
            new Color(235,215,255),
            new Color(219,234,211),
            new Color(210,230,230),
            new Color(255,228,196),
            new Color(255,220,210)
    };

    private static Random rand = new Random();

    public static void apply(Component comp) {

        /* ---------- BUTTONS ---------- */
        if(comp instanceof JPanel panel){
            panel.setOpaque(false);
        }
        if(comp instanceof JButton btn){

            Color base = pastel[rand.nextInt(pastel.length)];
            Color hover = base.darker();

            btn.setBackground(base);
            btn.setForeground(new Color(60,60,60));
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setBorder(new RoundedBorder(20));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setOpaque(true);
            btn.setContentAreaFilled(false);
            btn.addMouseListener(new MouseAdapter() {

                public void mouseEntered(MouseEvent e){
                    btn.setBackground(hover);
                }

                public void mouseExited(MouseEvent e){
                    btn.setBackground(base);
                }
            });
        }

        /* ---------- TEXT FIELDS ---------- */

       if (comp instanceof JTextArea area) {

    area.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    area.setForeground(Color.WHITE);
    area.setCaretColor(Color.WHITE);

    area.setBackground(new Color(255,255,255,80));
    area.setOpaque(true);

    area.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255,255,255,150), 1, true),
            BorderFactory.createEmptyBorder(14,18,14,18)
    ));

    area.setLineWrap(true);
    area.setWrapStyleWord(true);
}

        /* ---------- TEXT AREA ---------- */

    if (comp instanceof JTextField field) {

    field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    field.setForeground(Color.WHITE);
    field.setCaretColor(Color.WHITE);

    // glass effect background
    field.setBackground(new Color(255,255,255,80));
    field.setOpaque(true);

    field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255,255,255,150), 1, true),
            BorderFactory.createEmptyBorder(12,18,12,18)
    ));

    field.setPreferredSize(new Dimension(280,40));
}

        /* ---------- TABLE ---------- */

        if(comp instanceof JTable table){

            table.setRowHeight(28);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            table.setGridColor(new Color(230,230,230));

            JTableHeader header = table.getTableHeader();
            header.setFont(new Font("Segoe UI", Font.BOLD, 14));
            header.setBackground(new Color(235,235,245));
        }

        /* ---------- SCROLL PANE ---------- */

        if(comp instanceof JScrollPane pane){
            pane.setBorder(new RoundedBorder(15));
        }

        /* ---------- LABEL ---------- */

        if(comp instanceof JLabel label){

            label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            label.setForeground(Color.WHITE);
        }

        /* ---------- COMBO BOX ---------- */

        if(comp instanceof JComboBox combo){

            combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            combo.setBorder(new RoundedBorder(15));
        }

        /* ---------- CHECK BOX ---------- */

        if(comp instanceof JCheckBox check){

            check.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            check.setBackground(new Color(250,250,252));
        }

        /* ---------- PANEL ---------- */

        if(comp instanceof JPanel panel){

            panel.setBackground(new Color(250,250,252));
        }

        /* ---------- RECURSION ---------- */

        if(comp instanceof Container container){

            for(Component child : container.getComponents()){
                apply(child);
            }
        }
    }


    /* ---------- ROUNDED BORDER ---------- */

    static class RoundedBorder extends AbstractBorder {

        private int radius;

        RoundedBorder(int radius){
            this.radius = radius;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height){

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(new Color(210,210,210));

            g2.drawRoundRect(
                    x,
                    y,
                    width-1,
                    height-1,
                    radius,
                    radius
            );
        }

        public Insets getBorderInsets(Component c){
            return new Insets(8,12,8,12);
        }
    }
}