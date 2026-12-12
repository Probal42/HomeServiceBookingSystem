
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Color;

public class AdminManagementPanel extends JPanel {

    private MainContentPanel mainContentPanel;
    private JTable adminTable;
    private DefaultTableModel tableModel;

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton createButton;
    private JButton changePasswordButton;
    private JButton deleteButton;
    private JButton refreshButton;
    private JButton clearButton;

    public AdminManagementPanel(MainContentPanel mainContentPanel) {

    this.mainContentPanel = mainContentPanel;

        setLayout(new BorderLayout(15, 15));

        setBackground(Color.WHITE);

        setBorder(
                BorderFactory.createEmptyBorder(
                        25, 30, 25, 30
                )
        );

        // Page heading
        JLabel heading = new JLabel(
                "Administrator Management"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Administrator table
        String[] columns = {
            "Admin ID",
            "Username"
        };

        tableModel = new DefaultTableModel(
                columns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        adminTable = new JTable(tableModel);

        adminTable.setRowHeight(28);

        JScrollPane tableScrollPane = new JScrollPane(
                adminTable
        );

        // Admin form
        JPanel formPanel = new JPanel(
                new GridLayout(2, 2, 10, 10)
        );

        formPanel.setBackground(Color.WHITE);

        formPanel.add(new JLabel("Username:"));

        usernameField = new JTextField();
        formPanel.add(usernameField);

        formPanel.add(new JLabel("Password:"));

        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        // Center section
        JPanel centerPanel = new JPanel(
                new BorderLayout(10, 15)
        );

        centerPanel.setBackground(Color.WHITE);

        centerPanel.add(
                tableScrollPane,
                BorderLayout.CENTER
        );

        centerPanel.add(
                formPanel,
                BorderLayout.SOUTH
        );

        add(centerPanel, BorderLayout.CENTER);

        // Action buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        buttonPanel.setBackground(Color.WHITE);

        createButton = new JButton("Create Admin");
        changePasswordButton = new JButton("Change Password");
        deleteButton = new JButton("Delete Admin");
        refreshButton = new JButton("Refresh");
        clearButton = new JButton("Clear");

        buttonPanel.add(createButton);
        buttonPanel.add(changePasswordButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(clearButton);
        JButton backButton = new JButton("Back to Dashboard");

backButton.addActionListener(e ->
        mainContentPanel.showScreen("ADMIN_DASHBOARD")
);

buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

    }

}
