
package com.homeservice.homeservicebookingsystem.view;

import com.homeservice.homeservicebookingsystem.controller.ProviderController;
import com.homeservice.homeservicebookingsystem.model.ServiceProvider;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Color;
import com.homeservice.homeservicebookingsystem.controller.CustomerController;
import com.homeservice.homeservicebookingsystem.controller.BookingController;
import com.homeservice.homeservicebookingsystem.controller.ProviderServiceController;

import com.homeservice.homeservicebookingsystem.model.Customer;
import com.homeservice.homeservicebookingsystem.model.Booking;
import com.homeservice.homeservicebookingsystem.model.ProviderService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.swing.JOptionPane;
import com.toedter.calendar.JDateChooser;
import java.util.Date;
import java.time.ZoneId;

public class BookingPanel extends JPanel {

    private MainContentPanel mainContentPanel;
    private int selectedProviderServiceId = -1;
    private final ProviderController providerController = new ProviderController();
    private final CustomerController customerController = new CustomerController();
    private final BookingController bookingController = new BookingController();
    private final ProviderServiceController providerServiceController = new ProviderServiceController();

    private List<ServiceProvider> providers;
    private JTextField nameField;
    private JTextField phoneField;
    private JDateChooser dateChooser;
    private JComboBox<String> hourComboBox;
    private JComboBox<String> minuteComboBox;
    private JComboBox<String> periodComboBox;
    private JTextField addressField;
    private JComboBox<String> providerComboBox;
    private JTextArea instructionsArea;
    private JButton submitButton;
    public BookingPanel(MainContentPanel mainContentPanel) {
        this.mainContentPanel = mainContentPanel;
        setLayout(new BorderLayout(15, 20));

        setBackground(Color.WHITE);

        setBorder(
                BorderFactory.createEmptyBorder(
                        30, 100, 30, 100
                )
        );

        // Page heading
        JLabel heading = new JLabel(
                "Book Your Home Service"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Booking form
        JPanel formPanel = new JPanel(
                new GridLayout(8, 2, 15, 15)
        );

        formPanel.setBackground(Color.WHITE);

        // Customer name
        formPanel.add(new JLabel("Full Name:"));

        nameField = new JTextField();
        formPanel.add(nameField);

        // Phone number
        formPanel.add(new JLabel("Contact Number:"));

        phoneField = new JTextField();
        formPanel.add(phoneField);

        // Provider selection
        formPanel.add(new JLabel("Select Provider:"));

        providerComboBox = new JComboBox<>();

        formPanel.add(providerComboBox);

        // Booking date
formPanel.add(new JLabel("Select Booking Date:"));

dateChooser = new JDateChooser();

dateChooser.setDateFormatString("yyyy-MM-dd");

dateChooser.setMinSelectableDate(new Date());

dateChooser.setDate(new Date());

dateChooser.setPreferredSize(
        new java.awt.Dimension(200, 30)
);

formPanel.add(dateChooser);

        // Booking time
formPanel.add(new JLabel("Select Booking Time:"));

JPanel timePanel = new JPanel(
        new java.awt.FlowLayout(
                java.awt.FlowLayout.LEFT, 5, 0
        )
);

timePanel.setBackground(Color.WHITE);

// Hour selection
hourComboBox = new JComboBox<>();

for (int i = 1; i <= 12; i++) {
    hourComboBox.addItem(String.format("%02d", i));
}

// Minute selection
minuteComboBox = new JComboBox<>();

for (int i = 0; i < 60; i++) {
    minuteComboBox.addItem(String.format("%02d", i));
}

// AM / PM selection
periodComboBox = new JComboBox<>(
        new String[]{"AM", "PM"}
);

timePanel.add(hourComboBox);
timePanel.add(new JLabel(":"));
timePanel.add(minuteComboBox);
timePanel.add(periodComboBox);

formPanel.add(timePanel);

        // Service address
        formPanel.add(new JLabel("Service Address:"));

        addressField = new JTextField();
        formPanel.add(addressField);

        // Additional instructions
        formPanel.add(new JLabel("Additional Instructions:"));

        instructionsArea = new JTextArea(3, 20);
        instructionsArea.setLineWrap(true);
        instructionsArea.setWrapStyleWord(true);

        formPanel.add(
                new JScrollPane(instructionsArea)
        );

        // Submit button
        submitButton = new JButton("Submit Booking");

        submitButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        submitButton.setBackground(
                new Color(25, 45, 75)
        );

        submitButton.setForeground(Color.WHITE);

        submitButton.setFocusPainted(false);
        submitButton.addActionListener(e -> submitBooking());

        formPanel.add(new JLabel(""));
        formPanel.add(submitButton);

        add(formPanel, BorderLayout.CENTER);
        loadProviders();
    }
private void loadProviders() {

    providers = providerController.getApprovedProviders();

    providerComboBox.removeAllItems();

    providerComboBox.addItem("Select a Provider");

    for (ServiceProvider provider : providers) {

        providerComboBox.addItem(
                provider.getFullName()
                + " - "
                + provider.getPhone()
        );
    }
}
public void setSelectedProviderService(
        int providerServiceId,
        String providerName,
        String serviceName) {

    selectedProviderServiceId = providerServiceId;

    providerComboBox.removeAllItems();

    providerComboBox.addItem(
            providerName + " - " + serviceName
    );

    providerComboBox.setSelectedIndex(0);
}
private void submitBooking() {

    String name = nameField.getText().trim();
    String phone = phoneField.getText().trim();
    Date selectedDate = dateChooser.getDate();
    int hour = Integer.parseInt(
        (String) hourComboBox.getSelectedItem()
);

int minute = Integer.parseInt(
        (String) minuteComboBox.getSelectedItem()
);

String period = (String) periodComboBox.getSelectedItem();
    String address = addressField.getText().trim();
    String instructions = instructionsArea.getText().trim();

    // Validate required fields
    if (name.isEmpty() || phone.isEmpty()
        || selectedDate == null
        || address.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please fill in all required fields."
        );
        return;
    }

    // Validate phone number
    if (!phone.matches("01[3-9]\\d{8}")) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid Bangladesh phone number."
        );
        return;
    }

    // Validate selected provider service
    if (selectedProviderServiceId <= 0) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a service provider first."
        );
        return;
    }

    try {

        LocalDate bookingDate = selectedDate.toInstant()
        .atZone(ZoneId.systemDefault())
        .toLocalDate();
        int hour24 = hour % 12;

if ("PM".equals(period)) {
    hour24 += 12;
}

LocalTime bookingTime = LocalTime.of(hour24, minute);

        if (bookingDate.isBefore(LocalDate.now())) {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking date cannot be in the past."
            );
            return;
        }

        // Get provider service and price from database
        ProviderService providerService =
                providerServiceController.getProviderServiceById(
                        selectedProviderServiceId
                );

        if (providerService == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selected service could not be found."
            );
            return;
        }

        // Confirm that the provider is still approved
        boolean providerApproved = false;

        List<ServiceProvider> approvedProviders =
                providerController.getApprovedProviders();

        for (ServiceProvider provider : approvedProviders) {

            if (provider.getProviderId()
                    == providerService.getProviderId()) {

                providerApproved = true;
                break;
            }
        }

        if (!providerApproved) {

            JOptionPane.showMessageDialog(
                    this,
                    "This provider is no longer available."
            );
            return;
        }

        // Register customer
        Customer customer = new Customer(
                0,
                name,
                phone,
                address
        );

        int customerId =
                customerController.registerCustomerAndGetId(customer);

        if (customerId <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer registration failed. Please try again."
            );
            return;
        }

        // Create booking
        Booking booking = new Booking(
                0,
                customerId,
                selectedProviderServiceId,
                bookingDate,
                bookingTime,
                address,
                instructions,
                providerService.getPrice(),
                "PENDING",
                null
        );

        int bookingId = bookingController.createBooking(booking);

        if (bookingId > 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking submitted successfully!\n"
                    + "Your Booking ID: " + bookingId
                    + "\nTotal Amount: ৳"
                    + providerService.getPrice()
                    + "\nStatus: PENDING"
            );

            // Clear form
            nameField.setText("");
            phoneField.setText("");
            dateChooser.setDate(new Date());
            hourComboBox.setSelectedItem("09");
            minuteComboBox.setSelectedItem("00");
            periodComboBox.setSelectedItem("AM");
            addressField.setText("");
            instructionsArea.setText("");

            selectedProviderServiceId = -1;
            loadProviders();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking failed. Please try again."
            );
        }

    } catch (java.time.format.DateTimeParseException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Invalid date or time format.\n"
                + "Date: YYYY-MM-DD (Example: 2026-12-10)\n"
                + "Time: HH:MM (Example: 14:30)"
        );

    } catch (Exception ex) {

        ex.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Something went wrong while submitting your booking."
        );
    }
}
}
