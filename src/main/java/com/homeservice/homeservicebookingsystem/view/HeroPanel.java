
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Font;
import java.awt.Color;
import java.awt.Insets;

public class HeroPanel extends JPanel {

    public HeroPanel(MainContentPanel mainContentPanel) {

        setLayout(new GridBagLayout());

        setBackground(new Color(240, 245, 250));

        GridBagConstraints gbc = new GridBagConstraints();

        // Welcome heading
        JLabel heading = new JLabel(
                "Find Trusted Home Service Professionals",
                SwingConstants.CENTER
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 32)
        );

        heading.setForeground(new Color(25, 45, 75));

        // Description
        JLabel description = new JLabel(
                "Book reliable electricians, plumbers, cleaners and more.",
                SwingConstants.CENTER
        );

        description.setFont(
                new Font("Arial", Font.PLAIN, 17)
        );

        description.setForeground(new Color(90, 100, 115));

        // Explore button
        JButton exploreButton = new JButton("Explore Services");

        exploreButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        exploreButton.setBackground(new Color(25, 45, 75));

        exploreButton.setForeground(Color.WHITE);

        exploreButton.setFocusPainted(false);

        // Button navigation
        exploreButton.addActionListener(e ->
                mainContentPanel.showScreen("PROVIDERS")
        );

        // Heading position
        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.insets = new Insets(0, 20, 15, 20);

        add(heading, gbc);

        // Description position
        gbc.gridy = 1;

        gbc.insets = new Insets(0, 20, 25, 20);

        add(description, gbc);

        // Button position
        gbc.gridy = 2;

        gbc.insets = new Insets(0, 20, 0, 20);

        add(exploreButton, gbc);

    }
}
