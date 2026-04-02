package com.onlineblogging.onlinebloggingsystems.ui;

import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {

    private Image background;

    public BackgroundPanel() {

    try {

        java.net.URL url = new java.net.URL(
            "https://i.pinimg.com/736x/b7/42/66/b7426685cc0ce725a884bc40a527bb6a.jpg"
        );

        background = new ImageIcon(url).getImage();

    } catch (Exception e) {

        System.out.println("Failed to load background image");

    }
    }
    @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    Graphics2D g2 = (Graphics2D) g;

    // Draw background image
    if (background != null) {
        g2.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    // Add blur-like overlay (frosted effect)
    g2.setColor(new Color(255, 255, 255, 80)); // last value = transparency
    g2.fillRect(0, 0, getWidth(), getHeight());
}
}