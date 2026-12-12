
package com.homeservice.homeservicebookingsystem.view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.BoxLayout;
import java.awt.BorderLayout;

public class HomeFrame extends JFrame {

    private MainContentPanel mainContentPanel;

    public HomeFrame() {

        setTitle("HomeServe - Home Service Booking System");

        setSize(1000, 650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Main screen manager
mainContentPanel = new MainContentPanel();

// Header
HeaderPanel headerPanel = new HeaderPanel(mainContentPanel);

add(headerPanel, BorderLayout.NORTH);

// Main content
add(mainContentPanel, BorderLayout.CENTER);

        // Footer
        FooterPanel footerPanel = new FooterPanel();

        add(footerPanel, BorderLayout.SOUTH);

        setVisible(true);

    }

    public void showScreen(String screenName) {

        mainContentPanel.showScreen(screenName);

    }

}
