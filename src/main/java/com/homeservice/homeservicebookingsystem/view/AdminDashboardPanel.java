
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Color;
import com.homeservice.homeservicebookingsystem.controller.ProviderController;
import com.homeservice.homeservicebookingsystem.controller.CustomerController;
import com.homeservice.homeservicebookingsystem.controller.BookingController;

public class AdminDashboardPanel extends JPanel {
    private final MainContentPanel mainContentPanel;
    private final ProviderController providerController =
        new ProviderController();

private final CustomerController customerController =
        new CustomerController();

private final BookingController bookingController =
        new BookingController();
    private JLabel providerCountLabel;
    private JLabel customerCountLabel;
    private JLabel bookingCountLabel;

    private JButton providerButton;
    private JButton categoryButton;
    private JButton bookingButton;
    private JButton customerButton;
    private JButton adminButton;
    private JButton logoutButton;

    public AdminDashboardPanel(MainContentPanel mainContentPanel) {
        this.mainContentPanel = mainContentPanel;
        setLayout(new BorderLayout(20, 25));

        setBackground(new Color(245, 247, 250));

        setBorder(
                BorderFactory.createEmptyBorder(
                        30, 40, 30, 40
                )
        );

        // Dashboard heading
        JLabel heading = new JLabel("Admin Dashboard");

        heading.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Dashboard statistics
        JPanel statisticsPanel = new JPanel(
                new GridLayout(1, 3, 20, 20)
        );

        statisticsPanel.setBackground(
                new Color(245, 247, 250)
        );

        providerCountLabel = new JLabel(
                "Total Providers: 0",
                JLabel.CENTER
        );

        customerCountLabel = new JLabel(
                "Total Customers: 0",
                JLabel.CENTER
        );

        bookingCountLabel = new JLabel(
                "Total Bookings: 0",
                JLabel.CENTER
        );

        statisticsPanel.add(
                createStatisticCard(providerCountLabel)
        );

        statisticsPanel.add(
                createStatisticCard(customerCountLabel)
        );

        statisticsPanel.add(
                createStatisticCard(bookingCountLabel)
        );

        add(statisticsPanel, BorderLayout.CENTER);

        // Management buttons
        JPanel managementPanel = new JPanel(
                new GridLayout(2, 3, 15, 15)
        );

        managementPanel.setBackground(
                new Color(245, 247, 250)
        );

        providerButton = new JButton("Manage Providers");
        categoryButton = new JButton("Manage Categories");
        bookingButton = new JButton("Manage Bookings");
        customerButton = new JButton("Manage Customers");
        adminButton = new JButton("Manage Admins");
        logoutButton = new JButton("Logout");
        // Navigate to Provider Management
providerButton.addActionListener(e ->
        mainContentPanel.showScreen("MANAGE_PROVIDERS")
);

// Navigate to Category Management
categoryButton.addActionListener(e ->
        mainContentPanel.showScreen("MANAGE_CATEGORIES")
);

// Navigate to Booking Management
bookingButton.addActionListener(e ->
        mainContentPanel.showScreen("MANAGE_BOOKINGS")
);

// Navigate to Customer Management
customerButton.addActionListener(e ->
        mainContentPanel.showScreen("MANAGE_CUSTOMERS")
);

// Navigate to Admin Management
adminButton.addActionListener(e ->
        mainContentPanel.showScreen("MANAGE_ADMINS")
);

// Logout and return to Home
logoutButton.addActionListener(e ->
        mainContentPanel.showScreen("HOME")
);

        managementPanel.add(providerButton);
        managementPanel.add(categoryButton);
        managementPanel.add(bookingButton);
        managementPanel.add(customerButton);
        managementPanel.add(adminButton);
        managementPanel.add(logoutButton);

        add(managementPanel, BorderLayout.SOUTH);
        updateDashboardCounts();
    }

    // Create statistic card
    private JPanel createStatisticCard(JLabel label) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        BorderFactory.createEmptyBorder(
                                25, 10, 25, 10
                        )
                )
        );

        label.setFont(
                new Font("Arial", Font.BOLD, 17)
        );

        label.setForeground(
                new Color(25, 45, 75)
        );

        card.add(label, BorderLayout.CENTER);

        return card;
    }
public void updateDashboardCounts() {

    int totalProviders =
            providerController.getAllProviders().size();

    int totalCustomers =
            customerController.getAllCustomers().size();

    int totalBookings =
            bookingController.getAllBookings().size();

    providerCountLabel.setText(
            "Total Providers: " + totalProviders
    );

    customerCountLabel.setText(
            "Total Customers: " + totalCustomers
    );

    bookingCountLabel.setText(
            "Total Bookings: " + totalBookings
    );
}
}
