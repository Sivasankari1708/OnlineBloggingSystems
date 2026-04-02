package com.onlineblogging.onlinebloggingsystems.ui;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    private JPanel contentPanel;
    private CardLayout cardLayout;

    public MainDashboard() {

        setTitle("Online Blogging System");
        setSize(1100,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        getRootPane().setBackground(new Color(240,250,240)); // pastel green

        Color sidebarColor = new Color(230,245,235);
        Color backgroundColor = new Color(230,245,235);

        // HEADER
        JLabel header = new JLabel("Online Blogging System");
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setBorder(BorderFactory.createEmptyBorder(15,25,15,25));

        add(header, BorderLayout.NORTH);

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(sidebarColor);
        sidebar.setPreferredSize(new Dimension(230,0));
        sidebar.setLayout(new GridLayout(9,1,10,10));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20,15,20,15));

        // CONTENT PANEL
        cardLayout = new CardLayout();
        contentPanel = new BackgroundPanel();
        contentPanel.setLayout(cardLayout);


        // ADD PANELS (Your forms must extend JPanel)
        contentPanel.add(new UserForm(), "USER");
        contentPanel.add(new CreatePostForm(), "POST");
        contentPanel.add(new ViewPostsForm(), "VIEW");
        contentPanel.add(new CreateDraftForm(), "DRAFT");
        contentPanel.add(new CommentForm(), "COMMENT");
        contentPanel.add(new FollowUserForm(), "FOLLOW");
        contentPanel.add(new LikeBookmarkForm(), "LIKE");
        contentPanel.add(new NotificationForm(), "NOTIFY");
        contentPanel.add(new ReportForm(), "REPORT");

        // SIDEBAR BUTTONS
        sidebar.add(createSidebarButton("Create User", "USER"));
        sidebar.add(createSidebarButton("Create Post", "POST"));
        sidebar.add(createSidebarButton("View Posts", "VIEW"));
        sidebar.add(createSidebarButton("Create Draft", "DRAFT"));
        sidebar.add(createSidebarButton("Add Comment", "COMMENT"));
        sidebar.add(createSidebarButton("Follow User", "FOLLOW"));
        sidebar.add(createSidebarButton("Like / Bookmark", "LIKE"));
        sidebar.add(createSidebarButton("Notifications", "NOTIFY"));
        sidebar.add(createSidebarButton("Report Post", "REPORT"));

        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
        PastelStyler.apply(this);
    }

    private JButton createSidebarButton(String text, String card) {

        JButton button = new JButton(text);

        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Pastel color
        button.setBackground(new Color(230,235,250));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210,210,230)),
                BorderFactory.createEmptyBorder(10,10,10,10)
        ));

        button.addActionListener(e -> cardLayout.show(contentPanel, card));
        return button;
    }
}