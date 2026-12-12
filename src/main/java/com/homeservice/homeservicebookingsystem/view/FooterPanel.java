
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Color;
import java.awt.GridLayout;

public class FooterPanel extends JPanel {

    public FooterPanel() {

        setLayout(new BorderLayout(10, 15));

        setBackground(new Color(25, 45, 75));

        setBorder(
                BorderFactory.createEmptyBorder(
                        25, 40, 20, 40
                )
        );

        // Branding
        JLabel brandLabel = new JLabel("HomeServe");

        brandLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        brandLabel.setForeground(Color.WHITE);

        // Description
        JLabel descriptionLabel = new JLabel(
                "Your trusted partner for home services."
        );

        descriptionLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        descriptionLabel.setForeground(
                new Color(210, 220, 235)
        );

        // Contact information
        JPanel contactPanel = new JPanel(
                new GridLayout(2, 1, 0, 5)
        );

        contactPanel.setOpaque(false);

        JLabel contactTitle = new JLabel("Contact Information");
        contactTitle.setFont(
                new Font("Arial", Font.BOLD, 15)
        );
        contactTitle.setForeground(Color.WHITE);

        JLabel contactDetails = new JLabel(
                "Email: support@homeserve.com | Phone: +880 1XXXXXXXXX"
        );

        contactDetails.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        contactDetails.setForeground(
                new Color(210, 220, 235)
        );

        contactPanel.add(contactTitle);
        contactPanel.add(contactDetails);

        // Upper footer section
        JPanel upperPanel = new JPanel(
                new BorderLayout(20, 10)
        );

        upperPanel.setOpaque(false);

        JPanel brandingPanel = new JPanel(
                new GridLayout(2, 1, 0, 5)
        );

        brandingPanel.setOpaque(false);
        brandingPanel.add(brandLabel);
        brandingPanel.add(descriptionLabel);

        upperPanel.add(brandingPanel, BorderLayout.WEST);
        upperPanel.add(contactPanel, BorderLayout.EAST);

        // Copyright
        JLabel copyrightLabel = new JLabel(
                "© 2026 HomeServe. All Rights Reserved.",
                JLabel.CENTER
        );

        copyrightLabel.setFont(
                new Font("Arial", Font.PLAIN, 12)
        );

        copyrightLabel.setForeground(
                new Color(180, 195, 215)
        );

        add(upperPanel, BorderLayout.CENTER);
        add(copyrightLabel, BorderLayout.SOUTH);

    }
}
