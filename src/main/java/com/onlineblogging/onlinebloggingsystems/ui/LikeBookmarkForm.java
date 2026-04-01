package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.BookmarkDAO;
import com.onlineblogging.onlinebloggingsystems.dao.LikeDAO;

import javax.swing.*;
import java.awt.*;

public class LikeBookmarkForm extends JFrame {

    private JTextField userField;
    private JTextField postField;

    public LikeBookmarkForm() {
        setTitle("Like / Bookmark Actions");
        setSize(500, 250);
        setLocationRelativeTo(null);

        userField = new JTextField();
        postField = new JTextField();

        JButton likeBtn = new JButton("Like Post");
        JButton unlikeBtn = new JButton("Unlike Post");
        JButton bookmarkBtn = new JButton("Bookmark Post");
        JButton removeBookmarkBtn = new JButton("Remove Bookmark");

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

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.add(new JLabel("User ID:"));
        form.add(userField);
        form.add(new JLabel("Post ID:"));
        form.add(postField);

        JPanel buttons = new JPanel(new GridLayout(2, 2, 10, 10));
        buttons.add(likeBtn);
        buttons.add(unlikeBtn);
        buttons.add(bookmarkBtn);
        buttons.add(removeBookmarkBtn);

        JPanel wrapper = new JPanel(new BorderLayout(10, 10));
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        wrapper.add(form, BorderLayout.NORTH);
        wrapper.add(buttons, BorderLayout.CENTER);

        add(wrapper);
    }
}