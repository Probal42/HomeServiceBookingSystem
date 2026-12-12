
package com.homeservice.homeservicebookingsystem.controller;

import com.homeservice.homeservicebookingsystem.dao.AdminDAO;
import com.homeservice.homeservicebookingsystem.model.Admin;
import com.homeservice.homeservicebookingsystem.util.PasswordUtil;

public class AdminController {

    private final AdminDAO adminDAO = new AdminDAO();

public Admin login(String username, String password) {

    // Validate empty input
    if (username == null || username.trim().isEmpty()
            || password == null || password.isEmpty()) {

        return null;
    }

    // Authenticate admin
    return adminDAO.loginAdmin(username.trim(), password);
}

public java.util.List<Admin> getAllAdmins() {

    return adminDAO.getAllAdmins();
}

public boolean changePassword(
        int adminId,
        String newPassword) {

    if (newPassword == null || newPassword.length() < 8) {
        return false;
    }

    String hashedPassword =
            PasswordUtil.hashPassword(newPassword);

    return adminDAO.updateAdminPassword(
            adminId,
            hashedPassword
    );
}

public boolean createAdmin(String username, String password) {

    if (username == null || username.trim().isEmpty()
            || password == null || password.length() < 8) {

        return false;
    }

    String hashedPassword =
            PasswordUtil.hashPassword(password);

    Admin admin = new Admin(
            0,
            username.trim(),
            hashedPassword
    );

    return adminDAO.addAdmin(admin);
}

public Admin getAdminById(int adminId) {

    if (adminId <= 0) {
        return null;
    }

    return adminDAO.getAdminById(adminId);
}


public boolean deleteAdmin(int adminId) {

    if (adminId <= 0) {
        return false;
    }

    // Prevent deletion of the last admin
    if (adminDAO.getAllAdmins().size() <= 1) {
        return false;
    }

    return adminDAO.deleteAdmin(adminId);
}


}
