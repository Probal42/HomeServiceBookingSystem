package com.homeservice.homeservicebookingsystem.view;

import com.homeservice.homeservicebookingsystem.model.BookingDetails;
import com.homeservice.homeservicebookingsystem.controller.BookingController;
import com.homeservice.homeservicebookingsystem.model.Booking;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Color;

public class BookingManagementPanel extends JPanel {
    private MainContentPanel mainContentPanel;
    private final BookingController bookingController = new BookingController();
    private JTable bookingTable;
    private DefaultTableModel tableModel;

    private JTextField searchField;
    private JComboBox<String> statusFilter;

    private JButton searchButton;
    private JButton acceptButton;
    private JButton rejectButton;
    private JButton completeButton;
    private JButton cancelButton;
    private JButton refreshButton;

    public BookingManagementPanel(MainContentPanel mainContentPanel) {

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
                "Booking Management"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Booking search and filter
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        searchPanel.setBackground(Color.WHITE);

        searchField = new JTextField(12);

        searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchBooking());

        statusFilter = new JComboBox<>(
                new String[]{
                    "ALL",
                    "PENDING",
                    "ACCEPTED",
                    "REJECTED",
                    "COMPLETED",
                    "CANCELLED"
                }
        );

        searchPanel.add(new JLabel("Booking ID:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        searchPanel.add(new JLabel("Status:"));
        searchPanel.add(statusFilter);

        // Booking table
        String[] columns = {
            "Booking ID",
            "Customer Name",
            "Customer Phone",
            "Provider Name",
            "Service",
            "Date",
            "Time",
            "Amount",
            "Status"
        };

        tableModel = new DefaultTableModel(
                columns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookingTable = new JTable(tableModel);

        bookingTable.setRowHeight(28);

        JScrollPane tableScrollPane = new JScrollPane(
                bookingTable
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

        // Booking action buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        buttonPanel.setBackground(Color.WHITE);

        acceptButton = new JButton("Accept");
        rejectButton = new JButton("Reject");
        completeButton = new JButton("Complete");
        cancelButton = new JButton("Cancel");
        refreshButton = new JButton("Refresh");
        acceptButton.addActionListener(e -> handleBookingAction("ACCEPT"));
        rejectButton.addActionListener(e -> handleBookingAction("REJECT"));
        completeButton.addActionListener(e -> handleBookingAction("COMPLETE"));
        cancelButton.addActionListener(e -> handleBookingAction("CANCEL"));
        refreshButton.addActionListener(e -> loadBookings());

        buttonPanel.add(acceptButton);
        buttonPanel.add(rejectButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(refreshButton);
        JButton backButton = new JButton("Back to Dashboard");

backButton.addActionListener(e ->
        mainContentPanel.showScreen("ADMIN_DASHBOARD")
);

buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
        loadBookings();
    }
private void loadBookings() {

    tableModel.setRowCount(0);

    List<BookingDetails> bookings =
            bookingController.getAllBookingDetails();

    for (BookingDetails booking : bookings) {

        Object[] row = {
            booking.getBookingId(),
            booking.getCustomerName(),
            booking.getCustomerPhone(),
            booking.getProviderName(),
            booking.getServiceName(),
            booking.getBookingDate(),
            booking.getBookingTime(),
            booking.getTotalAmount(),
            booking.getStatus()
        };

        tableModel.addRow(row);
    }
}
private void searchBooking() {

    String bookingIdText = searchField.getText().trim();

    if (bookingIdText.isEmpty()) {
        JOptionPane.showMessageDialog(
                this,
                "Please enter a Booking ID."
        );
        return;
    }

    try {
        int bookingId = Integer.parseInt(bookingIdText);

        List<BookingDetails> bookings =
                bookingController.getAllBookingDetails();

        tableModel.setRowCount(0);

        boolean found = false;

        for (BookingDetails booking : bookings) {

            if (booking.getBookingId() == bookingId) {

                Object[] row = {
                    booking.getBookingId(),
                    booking.getCustomerName(),
                    booking.getCustomerPhone(),
                    booking.getProviderName(),
                    booking.getServiceName(),
                    booking.getBookingDate(),
                    booking.getBookingTime(),
                    booking.getTotalAmount(),
                    booking.getStatus()
                };

                tableModel.addRow(row);
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(
                    this,
                    "No booking found with this ID."
            );
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid numeric Booking ID."
        );
    }
}
private void handleBookingAction(String action) {

    int selectedRow = bookingTable.getSelectedRow();

    // Check whether a booking is selected
    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a booking from the table."
        );

        return;
    }

    // Get Booking ID from selected row
    int bookingId = (int) tableModel.getValueAt(
            selectedRow, 0
    );

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to " + action.toLowerCase()
            + " Booking ID " + bookingId + "?",
            "Confirm Booking Action",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    boolean success = false;

    switch (action) {

        case "ACCEPT":
            success = bookingController.acceptBooking(bookingId);
            break;

        case "REJECT":
            success = bookingController.rejectBooking(bookingId);
            break;

        case "COMPLETE":
            success = bookingController.completeBooking(bookingId);
            break;

        case "CANCEL":
            success = bookingController.cancelBooking(bookingId);
            break;
    }

    if (success) {

        JOptionPane.showMessageDialog(
                this,
                "Booking status updated successfully!"
        );

        loadBookings();

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Action failed! Please check the booking status."
        );
    }
}
}
