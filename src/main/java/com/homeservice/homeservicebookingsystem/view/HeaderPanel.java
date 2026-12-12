
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.ImageIcon;
import java.awt.Image;

public class HeaderPanel extends JPanel {

    public HeaderPanel(MainContentPanel mainContentPanel) {

        setLayout(new BorderLayout());

        setBackground(new Color(25, 45, 75));

        setPreferredSize(new Dimension(1000, 75));

        // Company logo
        java.net.URL logoURL = getClass().getResource(
        "/images/homeserve-brand.png"
        );

        JLabel logoLabel;

        if (logoURL != null) {

        ImageIcon originalIcon = new ImageIcon(logoURL);

        Image scaledImage = originalIcon.getImage()
            .getScaledInstance(
                    190,
                    55,
                    Image.SCALE_SMOOTH
            );

        logoLabel = new JLabel(
            new ImageIcon(scaledImage)
        );

        } else {

            logoLabel = new JLabel("HomeServe");

            logoLabel.setFont(
            new Font("Arial", Font.BOLD, 26)
            );

            logoLabel.setForeground(Color.WHITE);
        }

        // Navigation panel
        JPanel navigationPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 15, 20)
        );

        navigationPanel.setOpaque(false);

        // Navigation buttons
        JButton homeButton = new JButton("Home");

        JButton servicesButton = new JButton("Services");

        JButton providerButton =
                new JButton("Become a Provider");

        JButton adminButton = new JButton("Admin");

        // Button actions
        homeButton.addActionListener(e ->
                mainContentPanel.showScreen("HOME")
        );

        servicesButton.addActionListener(e ->
                mainContentPanel.showScreen("PROVIDERS")
        );

        providerButton.addActionListener(e ->
                mainContentPanel.showScreen("REGISTER_PROVIDER")
        );

        adminButton.addActionListener(e ->
                mainContentPanel.showScreen("ADMIN_LOGIN")
        );

        // Add buttons
        navigationPanel.add(homeButton);
        navigationPanel.add(servicesButton);
        navigationPanel.add(providerButton);
        navigationPanel.add(adminButton);

        // Add components
        add(logoLabel, BorderLayout.WEST);

        add(navigationPanel, BorderLayout.EAST);

        setBorder(
                javax.swing.BorderFactory.createEmptyBorder(
                        0, 25, 0, 25
                )
        );
    }
}
