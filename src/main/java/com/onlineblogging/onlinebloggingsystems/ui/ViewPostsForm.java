package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.PostDAO;
import org.bson.Document;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewPostsForm extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    public ViewPostsForm() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,252));

        JLabel title = new JLabel("View Posts", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{
                "Post ID", "Author ID", "Title", "Category", "Likes", "Comments", "Published"
        }, 0);

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20,120,40,120));

        add(scrollPane, BorderLayout.CENTER);

        loadPosts();
    }

    private void loadPosts() {

        model.setRowCount(0);

        PostDAO dao = new PostDAO();
        List<Document> posts = dao.fetchAllPosts();

        for (Document post : posts) {

            model.addRow(new Object[]{
                    post.getObjectId("_id"),
                    post.getString("authorId"),
                    post.getString("title"),
                    post.getString("categoryName"),
                    post.getInteger("likesCount", 0),
                    post.getInteger("commentsCount", 0),
                    post.getBoolean("published", false)
            });

        }
    }
}