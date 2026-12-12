
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Color;

public class CustomerManagementPanel extends JPanel {
    private MainContentPanel mainContentPanel;
    private JTable customerTable;
    private DefaultTableModel tableModel;

    private JTextField searchField;

    private JButton searchButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton refreshButton;

    public CustomerManagementPanel(MainContentPanel mainContentPanel) {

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
                "Customer Management"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Search section
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        searchPanel.setBackground(Color.WHITE);

        searchField = new JTextField(20);

        searchButton = new JButton("Search");

        searchPanel.add(
                new JLabel("Customer ID / Phone:")
        );

        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // Customer table
        String[] columns = {
            "Customer ID",
            "Full Name",
            "Phone",
            "Address"
        };

        tableModel = new DefaultTableModel(
                columns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);

        customerTable.setRowHeight(28);

        JScrollPane tableScrollPane = new JScrollPane(
                customerTable
        );

        // Center section
        JPanel centerPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        centerPanel.setBackground(Color.WHITE);

        centerPanel.add(
                searchPanel,
                BorderLayout.NORTH
        );

        centerPanel.add(
                tableScrollPane,
                BorderLayout.CENTER
        );

        add(centerPanel, BorderLayout.CENTER);

        // Action buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        buttonPanel.setBackground(Color.WHITE);

        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        refreshButton = new JButton("Refresh");

        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        JButton backButton = new JButton("Back to Dashboard");

backButton.addActionListener(e ->
        mainContentPanel.showScreen("ADMIN_DASHBOARD")
);

buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

    }

}
