
package com.homeservice.homeservicebookingsystem.view;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import com.homeservice.homeservicebookingsystem.controller.ProviderController;
import com.homeservice.homeservicebookingsystem.controller.ProviderServiceController;
import com.homeservice.homeservicebookingsystem.controller.ServiceCategoryController;
import com.homeservice.homeservicebookingsystem.model.ServiceProvider;
import com.homeservice.homeservicebookingsystem.model.ProviderService;
import com.homeservice.homeservicebookingsystem.model.ServiceCategory;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProviderPanel extends JPanel {

    private final ProviderController providerController =
            new ProviderController();

    private final ProviderServiceController providerServiceController =
            new ProviderServiceController();

    private final ServiceCategoryController categoryController =
            new ServiceCategoryController();

    private final MainContentPanel mainContentPanel;

    private JComboBox<ServiceCategory> serviceComboBox;
    private JLabel tableHeading;
    private DefaultTableModel tableModel;
    private JTable providerTable;

    public ProviderPanel(MainContentPanel mainContentPanel) {

        this.mainContentPanel = mainContentPanel;

        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Top section
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("Find a Home Service Provider");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(25, 45, 75));

        topPanel.add(heading);
        topPanel.add(Box.createVerticalStrut(20));

        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        selectionPanel.setBackground(Color.WHITE);

        selectionPanel.add(new JLabel("Select a Service:"));

        serviceComboBox = new JComboBox<>();
        serviceComboBox.setPreferredSize(new Dimension(250, 32));

        selectionPanel.add(serviceComboBox);

        topPanel.add(selectionPanel);

        add(topPanel, BorderLayout.NORTH);

        // Table heading
        tableHeading = new JLabel("Available Providers");
        tableHeading.setFont(new Font("Arial", Font.BOLD, 20));
        tableHeading.setForeground(new Color(25, 45, 75));

        // Table
        String[] columns = {
    "Name", "Address", "Service Charge", "Action",
    "Provider Service ID"
};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        
providerTable = new JTable(tableModel);

// General table design
providerTable.setRowHeight(48);
providerTable.setFont(new Font("Arial", Font.PLAIN, 14));
providerTable.setForeground(new Color(45, 55, 70));
providerTable.setBackground(Color.WHITE);
providerTable.setSelectionBackground(new Color(220, 235, 250));
providerTable.setSelectionForeground(Color.BLACK);
providerTable.setShowGrid(true);
providerTable.setGridColor(new Color(230, 235, 240));
providerTable.setIntercellSpacing(new Dimension(8, 4));
providerTable.setFillsViewportHeight(true);
providerTable.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);

// Header design
providerTable.getTableHeader().setFont(
        new Font("Arial", Font.BOLD, 14)
);
providerTable.getTableHeader().setBackground(
        new Color(25, 45, 75)
);
providerTable.getTableHeader().setForeground(Color.WHITE);
providerTable.getTableHeader().setPreferredSize(
        new Dimension(0, 45)
);
providerTable.getTableHeader().setReorderingAllowed(false);

// Alternating row colors
providerTable.setDefaultRenderer(Object.class,
        new javax.swing.table.DefaultTableCellRenderer() {

    @Override
    public java.awt.Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        java.awt.Component component =
                super.getTableCellRendererComponent(
                        table, value, isSelected,
                        hasFocus, row, column);

        if (!isSelected) {
            component.setBackground(
                    row % 2 == 0
                    ? Color.WHITE
                    : new Color(242, 246, 250)
            );
        }

        setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        return component;
    }
});

// Book Now button appearance
providerTable.getColumnModel().getColumn(3)
        .setCellRenderer((table, value, isSelected, hasFocus, row, column) -> {

    JButton button = new JButton("Book Now");
    button.setFont(new Font("Arial", Font.BOLD, 12));
    button.setForeground(Color.WHITE);
    button.setBackground(new Color(35, 125, 85));
    button.setFocusPainted(false);
    button.setBorderPainted(false);
    button.setOpaque(true);
    button.setCursor(new Cursor(Cursor.HAND_CURSOR));

    return button;
});

// Column widths
providerTable.getColumnModel().getColumn(0).setPreferredWidth(160);
providerTable.getColumnModel().getColumn(1).setPreferredWidth(250);
providerTable.getColumnModel().getColumn(2).setPreferredWidth(150);
providerTable.getColumnModel().getColumn(3).setPreferredWidth(120);

// Hide internal Provider Service ID
providerTable.getColumnModel().getColumn(4).setMinWidth(0);
providerTable.getColumnModel().getColumn(4).setMaxWidth(0);
providerTable.getColumnModel().getColumn(4).setPreferredWidth(0);

// Handle Book Now clicks
providerTable.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {

        int row = providerTable.rowAtPoint(e.getPoint());
        int column = providerTable.columnAtPoint(e.getPoint());

        if (row >= 0 && column == 3) {

            String providerName =
                    tableModel.getValueAt(row, 0).toString();

            int providerServiceId = Integer.parseInt(
                    tableModel.getValueAt(row, 4).toString()
            );

            ServiceCategory selectedCategory =
                    (ServiceCategory) serviceComboBox.getSelectedItem();

            if (selectedCategory != null) {

                BookingPanel bookingPanel =
                        mainContentPanel.getBookingPanel();

                bookingPanel.setSelectedProviderService(
                        providerServiceId,
                        providerName,
                        selectedCategory.getCategoryName()
                );

                mainContentPanel.showScreen("BOOKING");
            }
        }
    }
});


        JScrollPane scrollPane = new JScrollPane(providerTable);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(tableHeading, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Load categories
        loadCategories();

        // Change service selection
        serviceComboBox.addActionListener(e -> loadProviders());

    }

    private void loadCategories() {

        serviceComboBox.removeAllItems();

        List<ServiceCategory> categories =
                categoryController.getAllCategories();

        for (ServiceCategory category : categories) {
            serviceComboBox.addItem(category);
        }
    }

    public void loadProviderCards() {
        loadCategories();
        loadProviders();
    }

    private void loadProviders() {

        tableModel.setRowCount(0);

        ServiceCategory selectedCategory =
                (ServiceCategory) serviceComboBox.getSelectedItem();

        if (selectedCategory == null) {
            tableHeading.setText("Available Providers");
            return;
        }

        String categoryName = selectedCategory.getCategoryName();

        tableHeading.setText(categoryName + "s");

        List<ServiceProvider> providers =
                providerController.getApprovedProviders();

        boolean found = false;

        for (ServiceProvider provider : providers) {

            List<ProviderService> services =
                    providerServiceController.getServicesByProviderId(
                            provider.getProviderId()
                    );

            for (ProviderService service : services) {

                if (service.getCategoryId()
                        == selectedCategory.getCategoryId()) {

                    found = true;

                    Object[] row = {
    provider.getFullName(),
    provider.getAddress(),
    "BDT " + service.getPrice().toString(),
    "Book Now",
    service.getProviderServiceId()
};

                    tableModel.addRow(row);
                }
            }
        }

        if (!found) {
            tableHeading.setText(
                    categoryName + "s - No providers available"
            );
        }
    }

}
