
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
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
import com.homeservice.homeservicebookingsystem.controller.ServiceCategoryController;
import com.homeservice.homeservicebookingsystem.model.ServiceCategory;
import java.util.List;

public class CategoryManagementPanel extends JPanel {
    private MainContentPanel mainContentPanel;
    private final ServiceCategoryController categoryController = new ServiceCategoryController();
    private JTable categoryTable;
    private DefaultTableModel tableModel;

    private JTextField categoryNameField;
    private JTextArea descriptionArea;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton refreshButton;

    public CategoryManagementPanel(MainContentPanel mainContentPanel) {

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
                "Service Category Management"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Category table
        String[] columns = {
            "Category ID",
            "Category Name",
            "Description"
        };

        tableModel = new DefaultTableModel(
                columns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        categoryTable = new JTable(tableModel);
        categoryTable.getSelectionModel().addListSelectionListener(e -> {

    if (!e.getValueIsAdjusting()) {

        int selectedRow = categoryTable.getSelectedRow();

        if (selectedRow != -1) {

            categoryNameField.setText(
                    tableModel.getValueAt(selectedRow, 1).toString()
            );

            Object description =
                    tableModel.getValueAt(selectedRow, 2);

            descriptionArea.setText(
                    description == null ? "" : description.toString()
            );
        }
    }
});

        categoryTable.setRowHeight(28);

        JScrollPane tableScrollPane = new JScrollPane(
                categoryTable
        );

        // Category form
        JPanel formPanel = new JPanel(
                new GridLayout(2, 2, 10, 10)
        );

        formPanel.setBackground(Color.WHITE);

        formPanel.add(new JLabel("Category Name:"));

        categoryNameField = new JTextField();
        formPanel.add(categoryNameField);

        formPanel.add(new JLabel("Description:"));

        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        formPanel.add(
                new JScrollPane(descriptionArea)
        );

        // Combine table and form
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

        addButton = new JButton("Add Category");
        addButton.addActionListener(e -> addCategory());
        updateButton = new JButton("Update");
        updateButton.addActionListener(e -> updateCategory());
        deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteCategory());
        clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearForm());
        refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadCategories());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);
        JButton backButton = new JButton("Back to Dashboard");

backButton.addActionListener(e ->
        mainContentPanel.showScreen("ADMIN_DASHBOARD")
);

buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
        loadCategories();
    }
private void loadCategories() {

    tableModel.setRowCount(0);

    List<ServiceCategory> categories =
            categoryController.getAllCategories();

    for (ServiceCategory category : categories) {

        Object[] row = {
            category.getCategoryId(),
            category.getCategoryName(),
            category.getDescription()
        };

        tableModel.addRow(row);
    }
}
private void clearForm() {
    categoryNameField.setText("");
    descriptionArea.setText("");
    categoryTable.clearSelection();
}
private void addCategory() {

    String categoryName = categoryNameField.getText().trim();
    String description = descriptionArea.getText().trim();

    if (categoryName.isEmpty()) {
        JOptionPane.showMessageDialog(
                this,
                "Please enter a category name."
        );
        return;
    }

    ServiceCategory category = new ServiceCategory(
            0,
            categoryName,
            description
    );

    boolean success = categoryController.addCategory(category);

    if (success) {
        JOptionPane.showMessageDialog(
                this,
                "Category added successfully!"
        );

        clearForm();
        loadCategories();

    } else {
        JOptionPane.showMessageDialog(
                this,
                "Category addition failed. The category may already exist."
        );
    }
}
private void updateCategory() {

    int selectedRow = categoryTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a category to update."
        );
        return;
    }

    String categoryName = categoryNameField.getText().trim();
    String description = descriptionArea.getText().trim();

    if (categoryName.isEmpty()) {
        JOptionPane.showMessageDialog(
                this,
                "Category name cannot be empty."
        );
        return;
    }

    int categoryId = (int) tableModel.getValueAt(selectedRow, 0);

    ServiceCategory category = new ServiceCategory(
            categoryId,
            categoryName,
            description
    );

    boolean success = categoryController.updateCategory(category);

    if (success) {
        JOptionPane.showMessageDialog(
                this,
                "Category updated successfully!"
        );

        clearForm();
        loadCategories();

    } else {
        JOptionPane.showMessageDialog(
                this,
                "Category update failed. The name may already exist."
        );
    }
}
private void deleteCategory() {

    int selectedRow = categoryTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a category to delete."
        );
        return;
    }

    int categoryId = (int) tableModel.getValueAt(selectedRow, 0);

    String categoryName =
            tableModel.getValueAt(selectedRow, 1).toString();

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete " + categoryName + "?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (confirm == JOptionPane.YES_OPTION) {

        boolean success = categoryController.deleteCategory(categoryId);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Category deleted successfully!"
            );

            clearForm();
            loadCategories();

        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Category deletion failed. It may be linked to existing providers."
            );
        }
    }
}
}
