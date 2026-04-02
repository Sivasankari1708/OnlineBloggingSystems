package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.BookmarkDAO;
import com.onlineblogging.onlinebloggingsystems.dao.LikeDAO;

import javax.swing.*;
import java.awt.*;

public class LikeBookmarkForm extends JPanel {

    private JTextField userField;
    private JTextField postField;

    public LikeBookmarkForm() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,252));

        JLabel title = new JLabel("Like / Bookmark Actions", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        add(title, BorderLayout.NORTH);

        userField = new JTextField();
        postField = new JTextField();

        JPanel form = new JPanel(new GridLayout(2,2,15,15));
        form.setBorder(BorderFactory.createEmptyBorder(30,120,30,120));
        form.setBackground(new Color(250,250,252));

        form.add(new JLabel("User ID:"));
        form.add(userField);

        form.add(new JLabel("Post ID:"));
        form.add(postField);

        add(form, BorderLayout.CENTER);

        JButton likeBtn = new JButton("Like Post");
        JButton unlikeBtn = new JButton("Unlike Post");
        JButton bookmarkBtn = new JButton("Bookmark Post");
        JButton removeBookmarkBtn = new JButton("Remove Bookmark");

        likeBtn.setBackground(new Color(200,220,255));
        unlikeBtn.setBackground(new Color(200,220,255));
        bookmarkBtn.setBackground(new Color(200,220,255));
        removeBookmarkBtn.setBackground(new Color(200,220,255));

        likeBtn.setFocusPainted(false);
        unlikeBtn.setFocusPainted(false);
        bookmarkBtn.setFocusPainted(false);
        removeBookmarkBtn.setFocusPainted(false);

        likeBtn.addActionListener(e -> {
            new LikeDAO().likePost(userField.getText().trim(), postField.getText().trim());
            JOptionPane.showMessageDialog(this, "Like action completed.");
        });

        unlikeBtn.addActionListener(e -> {
            new LikeDAO().unlikePost(userField.getText().trim(), postField.getText().trim());
            JOptionPane.showMessageDialog(this, "Unlike action completed.");
        });

        bookmarkBtn.addActionListener(e -> {
            new BookmarkDAO().bookmarkPost(userField.getText().trim(), postField.getText().trim());
            JOptionPane.showMessageDialog(this, "Bookmark action completed.");
        });

        removeBookmarkBtn.addActionListener(e -> {
            new BookmarkDAO().removeBookmark(userField.getText().trim(), postField.getText().trim());
            JOptionPane.showMessageDialog(this, "Remove bookmark action completed.");
        });

        JPanel buttons = new JPanel(new GridLayout(2,2,15,15));
        buttons.setBorder(BorderFactory.createEmptyBorder(20,120,40,120));
        buttons.setBackground(new Color(250,250,252));

        buttons.add(likeBtn);
        buttons.add(unlikeBtn);
        buttons.add(bookmarkBtn);
        buttons.add(removeBookmarkBtn);

        add(buttons, BorderLayout.SOUTH);
    }
}