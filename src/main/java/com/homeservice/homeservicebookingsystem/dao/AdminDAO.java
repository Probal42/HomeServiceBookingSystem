package com.homeservice.homeservicebookingsystem.dao;

import com.homeservice.homeservicebookingsystem.database.DBConnection;
import com.homeservice.homeservicebookingsystem.model.Admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.homeservice.homeservicebookingsystem.util.PasswordUtil;

public class AdminDAO {

public Admin getAdminByUsername(String username) {

    String sql = "SELECT * FROM admins WHERE username = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, username);

        try (ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {

                Admin admin = new Admin(
                        rs.getInt("admin_id"),
                        rs.getString("username"),
                        rs.getString("password")
                );

                return admin;
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

public List<Admin> getAllAdmins() {

    List<Admin> admins = new ArrayList<>();

    String sql = "SELECT * FROM admins";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {

            Admin admin = new Admin(
                    rs.getInt("admin_id"),
                    rs.getString("username"),
                    rs.getString("password")
            );

            admins.add(admin);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return admins;
}

public boolean addAdmin(Admin admin) {

    String sql = "INSERT INTO admins (username, password) "
            + "VALUES (?, ?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, admin.getUsername());
        pstmt.setString(2, admin.getPassword());

        int rowsAffected = pstmt.executeUpdate();

        return rowsAffected > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean updateAdminPassword(int adminId, String hashedPassword) {

    String sql = "UPDATE admins SET password = ? "
            + "WHERE admin_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, hashedPassword);
        pstmt.setInt(2, adminId);

        int rowsAffected = pstmt.executeUpdate();

        return rowsAffected > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public Admin getAdminById(int adminId) {

    String sql = "SELECT * FROM admins WHERE admin_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, adminId);

        try (ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {

                return new Admin(
                        rs.getInt("admin_id"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

public boolean deleteAdmin(int adminId) {

    String sql = "DELETE FROM admins WHERE admin_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, adminId);

        return pstmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}

public Admin loginAdmin(String username, String password) {

    Admin admin = getAdminByUsername(username);

    if (admin != null) {

        boolean isValid = PasswordUtil.verifyPassword(
                password,
                admin.getPassword()
        );

        if (isValid) {
            return admin;
        }
    }

    return null;
}

}
