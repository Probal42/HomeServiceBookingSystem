package com.homeservice.homeservicebookingsystem.controller;

import javax.swing.JOptionPane;

public class AdminSetup {

    public static void main(String[] args) {

        AdminController adminController =
                new AdminController();

        if (!adminController.getAllAdmins().isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "An admin account already exists."
            );

            return;
        }

        String username = JOptionPane.showInputDialog(
                null,
                "Enter admin username:"
        );

        if (username == null || username.trim().isEmpty()) {
            return;
        }

        String password = JOptionPane.showInputDialog(
                null,
                "Enter admin password (minimum 8 characters):"
        );

        if (password == null || password.length() < 8) {

            JOptionPane.showMessageDialog(
                    null,
                    "Password must contain at least 8 characters."
            );

            return;
        }

        boolean success = adminController.createAdmin(
                username,
                password
        );

        if (success) {

            JOptionPane.showMessageDialog(
                    null,
                    "Admin account created successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Admin account creation failed."
            );
        }
    }
}