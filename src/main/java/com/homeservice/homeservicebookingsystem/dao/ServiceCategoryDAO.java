package com.homeservice.homeservicebookingsystem.dao;

import com.homeservice.homeservicebookingsystem.database.DBConnection;
import com.homeservice.homeservicebookingsystem.model.ServiceCategory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServiceCategoryDAO {

    
    // Add a new service category
    public boolean addCategory(ServiceCategory category) {

        String sql = "INSERT INTO service_categories "
                   + "(category_name, description) "
                   + "VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, category.getCategoryName());
            pstmt.setString(2, category.getDescription());

            int rowsInserted = pstmt.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println("Error adding category: "
                    + e.getMessage());

            return false;
        }
    }

    
    // Get all service categories
    public List<ServiceCategory> getAllCategories() {

        List<ServiceCategory> categories = new ArrayList<>();

        String sql = "SELECT * FROM service_categories ORDER BY category_id ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                ServiceCategory category = new ServiceCategory(
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getString("description")
                );

                categories.add(category);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving categories: "
                    + e.getMessage());
        }

        return categories;
    }
    
    // Update an existing service category
    public boolean updateCategory(ServiceCategory category) {

        String sql = "UPDATE service_categories "
                   + "SET category_name = ?, description = ? "
                   + "WHERE category_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, category.getCategoryName());
            pstmt.setString(2, category.getDescription());
            pstmt.setInt(3, category.getCategoryId());

            int rowsUpdated = pstmt.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println("Error updating category: "
                    + e.getMessage());

            return false;
        }
    }
    
    // Delete a service category
    public boolean deleteCategory(int categoryId) {

        String sql = "DELETE FROM service_categories "
                   + "WHERE category_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, categoryId);

            int rowsDeleted = pstmt.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {

            System.out.println("Error deleting category: "
                    + e.getMessage());

            return false;
        }
    }

}
