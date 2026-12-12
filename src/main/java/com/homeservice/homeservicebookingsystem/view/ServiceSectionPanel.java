
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Color;

public class ServiceSectionPanel extends JPanel {

    public ServiceSectionPanel(MainContentPanel mainContentPanel) {

        setLayout(new BorderLayout(0, 20));

        setBackground(Color.WHITE);

        setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        // Section heading
        JLabel heading = new JLabel("Our Popular Services");

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(new Color(25, 45, 75));

        add(heading, BorderLayout.NORTH);

        // Service cards container
        JPanel cardsPanel = new JPanel(
                new GridLayout(2, 3, 20, 20)
        );

        cardsPanel.setBackground(Color.WHITE);

        // Add service cards
        cardsPanel.add(createServiceCard("Electrician", mainContentPanel));
        cardsPanel.add(createServiceCard("Plumber", mainContentPanel));
        cardsPanel.add(createServiceCard("Painter", mainContentPanel));
        cardsPanel.add(createServiceCard("AC Technician", mainContentPanel));
        cardsPanel.add(createServiceCard("Cleaner", mainContentPanel));
        cardsPanel.add(createServiceCard("Carpenter", mainContentPanel));

        add(cardsPanel, BorderLayout.CENTER);

    }

    // Create individual service card
    private JPanel createServiceCard(
            String serviceName,
            MainContentPanel mainContentPanel
    ) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBackground(new Color(240, 245, 250));

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        BorderFactory.createEmptyBorder(
                                20, 10, 20, 10
                        )
                )
        );

        JLabel serviceLabel = new JLabel(
                serviceName,
                JLabel.CENTER
        );

        serviceLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        serviceLabel.setForeground(
                new Color(25, 45, 75)
        );

        JButton viewButton = new JButton("View Providers");

        viewButton.setFocusPainted(false);

        // Navigate to provider browsing
        viewButton.addActionListener(e ->
                mainContentPanel.showScreen("PROVIDERS")
        );

        card.add(serviceLabel, BorderLayout.CENTER);

        card.add(viewButton, BorderLayout.SOUTH);

        return card;
    }

}
