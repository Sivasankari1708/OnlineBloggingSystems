package com.onlineblogging.onlinebloggingsystems.ui;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    public MainDashboard() {
        setTitle("Online Blogging System");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Online Blogging System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton createPostBtn = new JButton("Create Post");
        JButton viewPostsBtn = new JButton("View Posts");
        JButton createDraftBtn = new JButton("Create Draft");
        JButton likeBookmarkBtn = new JButton("Like / Bookmark");
        JButton notificationBtn = new JButton("Notifications");
        JButton reportBtn = new JButton("Report Post");

        createPostBtn.addActionListener(e -> new CreatePostForm().setVisible(true));
        viewPostsBtn.addActionListener(e -> new ViewPostsForm().setVisible(true));
        createDraftBtn.addActionListener(e -> new CreateDraftForm().setVisible(true));
        likeBookmarkBtn.addActionListener(e -> new LikeBookmarkForm().setVisible(true));
        notificationBtn.addActionListener(e -> new NotificationForm().setVisible(true));
        reportBtn.addActionListener(e -> new ReportForm().setVisible(true));

        JPanel buttonPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        buttonPanel.add(createPostBtn);
        buttonPanel.add(viewPostsBtn);
        buttonPanel.add(createDraftBtn);
        buttonPanel.add(likeBookmarkBtn);
        buttonPanel.add(notificationBtn);
        buttonPanel.add(reportBtn);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        add(mainPanel);
    }
}