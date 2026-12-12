
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Color;
import com.homeservice.homeservicebookingsystem.controller.ProviderController;
import com.homeservice.homeservicebookingsystem.controller.ServiceCategoryController;
import com.homeservice.homeservicebookingsystem.model.ServiceProvider;
import com.homeservice.homeservicebookingsystem.model.ServiceCategory;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.math.BigDecimal;
import java.util.List;

public class ProviderRegistrationPanel extends JPanel {
    private final ProviderController providerController =
            new ProviderController();

    private final ServiceCategoryController categoryController =
            new ServiceCategoryController();
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField addressField;
    private JTextField priceField;

    private JComboBox<String> serviceComboBox;
    private List<ServiceCategory> categories = new ArrayList<>();

    private JButton registerButton;

    public ProviderRegistrationPanel() {

        setLayout(new BorderLayout(15, 20));

        setBackground(Color.WHITE);

        setBorder(
                BorderFactory.createEmptyBorder(
                        30, 100, 30, 100
                )
        );

        // Page heading
        JLabel heading = new JLabel(
                "Become a HomeServe Provider"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Registration form
        JPanel formPanel = new JPanel(
                new GridLayout(6, 2, 15, 15)
        );

        formPanel.setBackground(Color.WHITE);

        // Full name
        formPanel.add(new JLabel("Full Name:"));

        nameField = new JTextField();
        formPanel.add(nameField);

        // Phone
        formPanel.add(new JLabel("Contact Number:"));

        phoneField = new JTextField();
        formPanel.add(phoneField);

        // Address
        formPanel.add(new JLabel("Address:"));

        addressField = new JTextField();
        formPanel.add(addressField);

        // Service category
        formPanel.add(new JLabel("Service Category:"));

        serviceComboBox = new JComboBox<>();

        loadCategories();

        formPanel.add(serviceComboBox);

        // Service price
        formPanel.add(new JLabel("Service Charge (BDT):"));

        priceField = new JTextField();
        formPanel.add(priceField);

        // Registration button
        registerButton = new JButton("Submit Registration");
        registerButton.addActionListener(e -> registerProvider());
        registerButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        registerButton.setBackground(
                new Color(25, 45, 75)
        );

        registerButton.setForeground(Color.WHITE);

        registerButton.setFocusPainted(false);

        formPanel.add(new JLabel(""));
        formPanel.add(registerButton);

        add(formPanel, BorderLayout.CENTER);

    }
    
// Load service categories from database
private void loadCategories() {

    categories = categoryController.getAllCategories();

    serviceComboBox.removeAllItems();

    serviceComboBox.addItem("Select Service");

    for (ServiceCategory category : categories) {

        serviceComboBox.addItem(
                category.getCategoryName()
        );
    }
}
private void registerProvider() {

    String name = nameField.getText().trim();
    String phone = phoneField.getText().trim();
    String address = addressField.getText().trim();
    String priceText = priceField.getText().trim();

    int selectedIndex = serviceComboBox.getSelectedIndex();

    if (name.isEmpty() || phone.isEmpty()
            || address.isEmpty() || priceText.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields."
        );
        return;
    }

    if (selectedIndex <= 0 || selectedIndex > categories.size()) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a service."
        );
        return;
    }

    try {

        BigDecimal price = new BigDecimal(priceText);

        if (price.compareTo(BigDecimal.ZERO) < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Price cannot be negative."
            );
            return;
        }

        ServiceCategory selectedCategory =
                categories.get(selectedIndex - 1);

        ServiceProvider provider = new ServiceProvider(
                0,
                name,
                phone,
                address,
                "PENDING"
        );

        boolean success = providerController.registerProvider(
                provider,
                selectedCategory.getCategoryId(),
                price
        );

        if (success) {

    JOptionPane.showMessageDialog(
            this,
            "Registration submitted successfully! Please wait for admin approval.",
            "Registration Successful",
            JOptionPane.INFORMATION_MESSAGE
    );

    nameField.setText("");
    phoneField.setText("");
    addressField.setText("");
    priceField.setText("");

    serviceComboBox.setSelectedIndex(0);



        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration failed. Please try again."
            );
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid price."
        );
    }
}
}
