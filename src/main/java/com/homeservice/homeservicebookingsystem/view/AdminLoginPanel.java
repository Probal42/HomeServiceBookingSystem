
package com.homeservice.homeservicebookingsystem.view;
import com.homeservice.homeservicebookingsystem.controller.AdminController;
import com.homeservice.homeservicebookingsystem.model.Admin;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Color;

public class AdminLoginPanel extends JPanel {
private final AdminController adminController = new AdminController();

private final MainContentPanel mainContentPanel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public AdminLoginPanel(MainContentPanel mainContentPanel) {
        this.mainContentPanel = mainContentPanel;
        setLayout(new BorderLayout(15, 20));

        setBackground(Color.WHITE);

        setBorder(
                BorderFactory.createEmptyBorder(
                        60, 150, 60, 150
                )
        );

        // Page heading
        JLabel heading = new JLabel(
                "Administrator Login",
                JLabel.CENTER
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Login form
        JPanel formPanel = new JPanel(
                new GridLayout(3, 2, 15, 20)
        );

        formPanel.setBackground(Color.WHITE);

        // Username
        formPanel.add(new JLabel("Username:"));

        usernameField = new JTextField();
        formPanel.add(usernameField);

        // Password
        formPanel.add(new JLabel("Password:"));

        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        // Login button
        loginButton = new JButton("Login");

        loginButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        loginButton.setBackground(
                new Color(25, 45, 75)
        );

        loginButton.setForeground(Color.WHITE);

        loginButton.setFocusPainted(false);
        loginButton.addActionListener(e -> loginAdmin());

        formPanel.add(new JLabel(""));
        formPanel.add(loginButton);

        add(formPanel, BorderLayout.CENTER);

    }
private void loginAdmin() {

    String username = usernameField.getText().trim();

    String password = new String(
            passwordField.getPassword()
    );

    Admin admin = adminController.login(
            username,
            password
    );

    if (admin != null) {

        JOptionPane.showMessageDialog(
                this,
                "Welcome, " + admin.getUsername() + "!",
                "Login Successful",
                JOptionPane.INFORMATION_MESSAGE
        );

        passwordField.setText("");

        mainContentPanel.showScreen("ADMIN_DASHBOARD");

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
        );

        passwordField.setText("");
    }
}
}
