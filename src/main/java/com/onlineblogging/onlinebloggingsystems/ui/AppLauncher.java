package com.onlineblogging.onlinebloggingsystems.ui;

import javax.swing.SwingUtilities;

public class AppLauncher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {PastelTheme.apply();
        new MainDashboard().setVisible(true);
        });
    }
}