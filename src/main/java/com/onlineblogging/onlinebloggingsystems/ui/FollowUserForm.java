package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.FollowGraphDAO;

import javax.swing.*;
import java.awt.*;

public class FollowUserForm extends JPanel {

    private JTextField txtFollowerId;
    private JTextField txtFollowingId;
    private JButton btnFollow;

    public FollowUserForm() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,252));

        JLabel title = new JLabel("Follow User", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(2,2,15,15));
        panel.setBorder(BorderFactory.createEmptyBorder(40,120,40,120));
        panel.setBackground(new Color(250,250,252));

        JLabel lblFollower = new JLabel("Follower ID:");
        JLabel lblFollowing = new JLabel("Following ID:");

        txtFollowerId = new JTextField();
        txtFollowingId = new JTextField();

        panel.add(lblFollower);
        panel.add(txtFollowerId);

        panel.add(lblFollowing);
        panel.add(txtFollowingId);

        add(panel, BorderLayout.CENTER);

        btnFollow = new JButton("Follow User");
        btnFollow.setBackground(new Color(200,220,255));
        btnFollow.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnFollow.setFocusPainted(false);

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(250,250,252));
        bottom.add(btnFollow);

        add(bottom, BorderLayout.SOUTH);

        btnFollow.addActionListener(e -> followUser());
    }

    private void followUser() {

        String follower = txtFollowerId.getText();
        String following = txtFollowingId.getText();

        FollowGraphDAO dao = new FollowGraphDAO();
        dao.followUser(follower, following);

        JOptionPane.showMessageDialog(this,"Follow relationship created!");
    }
}