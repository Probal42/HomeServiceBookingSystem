
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.BoxLayout;
import java.awt.CardLayout;

public class MainContentPanel extends JPanel {

    private CardLayout cardLayout;
    private BookingPanel bookingPanel;
    private AdminDashboardPanel adminDashboardPanel;
    private ProviderPanel providerPanel;
    public MainContentPanel() {

        cardLayout = new CardLayout();

        setLayout(cardLayout);

        // Home screen
JPanel homePanel = new JPanel();

homePanel.setLayout(
        new BoxLayout(homePanel, BoxLayout.Y_AXIS)
);

HeroPanel heroPanel = new HeroPanel(this);
homePanel.add(heroPanel);

ServiceSectionPanel serviceSection =
        new ServiceSectionPanel(this);

homePanel.add(serviceSection);

JScrollPane homeScrollPane =
        new JScrollPane(homePanel);

homeScrollPane.setBorder(null);

homeScrollPane.getVerticalScrollBar()
        .setUnitIncrement(16);

add(homeScrollPane, "HOME");

        // Provider browsing screen
        providerPanel = new ProviderPanel(this);
        add(providerPanel, "PROVIDERS");

        // Booking screen
        bookingPanel = new BookingPanel(this);
        add(bookingPanel, "BOOKING");

        // Provider registration screen
        ProviderRegistrationPanel registrationPanel =
                new ProviderRegistrationPanel();

        add(registrationPanel, "REGISTER_PROVIDER");

        // Admin login screen
        AdminLoginPanel adminLoginPanel = new AdminLoginPanel(this);

        add(adminLoginPanel, "ADMIN_LOGIN");

        // Admin dashboard
        AdminDashboardPanel admindashboardPanel =
        new AdminDashboardPanel(this);

        add(admindashboardPanel, "ADMIN_DASHBOARD");

        // Admin management screens
        add(new ProviderManagementPanel(this), "MANAGE_PROVIDERS");

        add(new CategoryManagementPanel(this), "MANAGE_CATEGORIES");

        add(new BookingManagementPanel(this), "MANAGE_BOOKINGS");

        add(new CustomerManagementPanel(this), "MANAGE_CUSTOMERS");

        add(new AdminManagementPanel(this), "MANAGE_ADMINS");

        // Show home screen initially
        showScreen("HOME");
    }

    public void showScreen(String screenName) {

    if ("ADMIN_DASHBOARD".equals(screenName)
            && adminDashboardPanel != null) {

        adminDashboardPanel.updateDashboardCounts();
    }
    if ("PROVIDERS".equals(screenName) && providerPanel != null) {
    providerPanel.loadProviderCards();
}
    cardLayout.show(this, screenName);
}
    public BookingPanel getBookingPanel() {
    return bookingPanel;
    }
}
