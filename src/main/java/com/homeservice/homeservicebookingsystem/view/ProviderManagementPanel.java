
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JOptionPane;
import com.homeservice.homeservicebookingsystem.controller.ProviderController;
import com.homeservice.homeservicebookingsystem.model.ServiceProvider;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Color;

public class ProviderManagementPanel extends JPanel {
    private final ProviderController providerController = new ProviderController();
    private JTable providerTable;
    private DefaultTableModel tableModel;

    private JButton approveButton;
    private JButton rejectButton;
    private JButton updateButton;
    private JButton deactivateButton;
    private JButton deleteButton;
    private JButton refreshButton;

    private MainContentPanel mainContentPanel;

    public ProviderManagementPanel(MainContentPanel mainContentPanel) {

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
                "Provider Management"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(
                new Color(25, 45, 75)
        );

        add(heading, BorderLayout.NORTH);

        // Provider table
        String[] columns = {
            "ID",
            "Full Name",
            "Phone",
            "Address",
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

        providerTable = new JTable(tableModel);

        providerTable.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(
                providerTable
        );

        add(scrollPane, BorderLayout.CENTER);

        // Action buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        buttonPanel.setBackground(Color.WHITE);

        approveButton = new JButton("Approve");
        approveButton.addActionListener(e -> approveSelectedProvider());
        rejectButton = new JButton("Reject");
        rejectButton.addActionListener(e -> rejectSelectedProvider());
        updateButton = new JButton("Update");
        deactivateButton = new JButton("Deactivate");
        deactivateButton.addActionListener(e -> deactivateSelectedProvider());
        deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteSelectedProvider());
        refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadPendingProviders());

        buttonPanel.add(approveButton);
        buttonPanel.add(rejectButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deactivateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        JButton backButton = new JButton("Back to Dashboard");

        backButton.addActionListener(e ->mainContentPanel.showScreen("ADMIN_DASHBOARD"));
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
        loadPendingProviders();
    }
    private void loadPendingProviders() {

    tableModel.setRowCount(0);

    List<ServiceProvider> providers =
            providerController.getAllProviders();

    for (ServiceProvider provider : providers) {

        Object[] row = {
            provider.getProviderId(),
            provider.getFullName(),
            provider.getPhone(),
            provider.getAddress(),
            provider.getApprovalStatus()
        };

        tableModel.addRow(row);
    }
}
    private void approveSelectedProvider() {

    int selectedRow = providerTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a provider first."
        );
        return;
    }

    int providerId = (int) tableModel.getValueAt(selectedRow, 0);

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to approve this provider?",
            "Confirm Approval",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        boolean success = providerController.approveProvider(providerId);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Provider approved successfully!"
            );

            loadPendingProviders();

        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Provider approval failed."
            );
        }
    }
}
private void rejectSelectedProvider() {

    int selectedRow = providerTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a provider first."
        );
        return;
    }

    int providerId = (int) tableModel.getValueAt(selectedRow, 0);

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to reject this provider?",
            "Confirm Rejection",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        boolean success = providerController.rejectProvider(providerId);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Provider rejected successfully!"
            );

            loadPendingProviders();

        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Provider rejection failed."
            );
        }
    }
}
private void deactivateSelectedProvider() {

    int selectedRow = providerTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a provider first."
        );
        return;
    }

    int providerId = (int) tableModel.getValueAt(selectedRow, 0);

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to deactivate this provider?",
            "Confirm Deactivation",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        boolean success = providerController.deactivateProvider(providerId);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Provider deactivated successfully!"
            );

            loadPendingProviders();

        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Provider deactivation failed."
            );
        }
    }
}
private void deleteSelectedProvider() {

    int selectedRow = providerTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a provider first."
        );
        return;
    }

    int providerId = (int) tableModel.getValueAt(selectedRow, 0);

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to permanently delete this provider?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (confirm == JOptionPane.YES_OPTION) {

        boolean success = providerController.deleteProvider(providerId);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Provider deleted successfully!"
            );

            loadPendingProviders();

        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Provider deletion failed. The provider may have booking history."
            );
        }
    }
}
}
