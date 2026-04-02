package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.UserDAO;
import org.bson.Document;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class UserForm extends JPanel {

    JTextField txtUserId;
    JTextField txtUsername;
    JTextField txtEmail;
    JTextField txtPasswordHash;
    JTextField txtName;
    JTextField txtPronouns;
    JTextField txtShortBio;
    JTextField txtAboutPageContent;
    JTextField txtProfileImageUrl;
    JTextField txtCustomDomain;
    JTextField txtRole;

    public UserForm() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,252));

        JLabel title = new JLabel("Create User", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(11,2,10,10));
        form.setBorder(BorderFactory.createEmptyBorder(20,80,20,80));
        form.setBackground(new Color(250,250,252));

        txtUserId = new JTextField();
        txtUsername = new JTextField();
        txtEmail = new JTextField();
        txtPasswordHash = new JTextField();
        txtName = new JTextField();
        txtPronouns = new JTextField();
        txtShortBio = new JTextField();
        txtAboutPageContent = new JTextField();
        txtProfileImageUrl = new JTextField();
        txtCustomDomain = new JTextField();
        txtRole = new JTextField();

        form.add(new JLabel("User ID")); form.add(txtUserId);
        form.add(new JLabel("Username")); form.add(txtUsername);
        form.add(new JLabel("Email")); form.add(txtEmail);
        form.add(new JLabel("Password Hash")); form.add(txtPasswordHash);
        form.add(new JLabel("Name")); form.add(txtName);
        form.add(new JLabel("Pronouns")); form.add(txtPronouns);
        form.add(new JLabel("Short Bio")); form.add(txtShortBio);
        form.add(new JLabel("About Page")); form.add(txtAboutPageContent);
        form.add(new JLabel("Profile Image URL")); form.add(txtProfileImageUrl);
        form.add(new JLabel("Custom Domain")); form.add(txtCustomDomain);
        form.add(new JLabel("Role")); form.add(txtRole);

        JButton create = new JButton("Create User");
        create.setBackground(new Color(200,220,255));
        create.setFocusPainted(false);

        create.addActionListener(e -> createUser());

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(250,250,252));
        bottom.add(create);

        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void createUser() {

        UserDAO dao = new UserDAO();

        Document user = new Document("userId", txtUserId.getText())
                .append("username", txtUsername.getText())
                .append("email", txtEmail.getText())
                .append("passwordHash", txtPasswordHash.getText())
                .append("name", txtName.getText())
                .append("pronouns", txtPronouns.getText())
                .append("shortBio", txtShortBio.getText())
                .append("aboutPageContent", txtAboutPageContent.getText())
                .append("profileImageURL", txtProfileImageUrl.getText())
                .append("customDomain", txtCustomDomain.getText())
                .append("joinedDate", new Date())
                .append("lastLoginAt", new Date())
                .append("isActive", true)
                .append("role", txtRole.getText());

        dao.createUser(user);

        JOptionPane.showMessageDialog(this,"User Created Successfully");
    }
}