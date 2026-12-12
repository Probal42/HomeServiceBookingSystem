
package com.homeservice.homeservicebookingsystem.dao;

import com.homeservice.homeservicebookingsystem.database.DBConnection;
import com.homeservice.homeservicebookingsystem.model.ServiceProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.homeservice.homeservicebookingsystem.model.ProviderService;
import java.sql.Statement;
import java.math.BigDecimal;

public class ServiceProviderDAO {

    // Add a new service provider
    public boolean addProvider(ServiceProvider provider) {

        String sql = "INSERT INTO service_providers "
                   + "(full_name, phone, address, approval_status) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, provider.getFullName());
            pstmt.setString(2, provider.getPhone());
            pstmt.setString(3, provider.getAddress());
            pstmt.setString(4, provider.getApprovalStatus());

            int rowsInserted = pstmt.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println("Error adding provider: " + e.getMessage());
            return false;
        }
    }
    
    // Get all service providers
    public List<ServiceProvider> getAllProviders() {

        List<ServiceProvider> providers = new ArrayList<>();

        String sql = "SELECT * FROM service_providers";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                ServiceProvider provider = new ServiceProvider(
                        rs.getInt("provider_id"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("approval_status")
                );

                providers.add(provider);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving providers: " + e.getMessage());
        }

        return providers;
    }
    
    
    // Get only approved service providers
    public List<ServiceProvider> getApprovedProviders() {

        List<ServiceProvider> providers = new ArrayList<>();

        String sql = "SELECT * FROM service_providers "
                   + "WHERE approval_status = 'APPROVED'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                ServiceProvider provider = new ServiceProvider(
                        rs.getInt("provider_id"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("approval_status")
                );

                providers.add(provider);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving approved providers: "
                    + e.getMessage());
        }

        return providers;
    }
    
    // Update service provider information
    public boolean updateProvider(ServiceProvider provider) {

        String sql = "UPDATE service_providers "
                   + "SET full_name = ?, phone = ?, address = ? "
                   + "WHERE provider_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, provider.getFullName());
            pstmt.setString(2, provider.getPhone());
            pstmt.setString(3, provider.getAddress());
            pstmt.setInt(4, provider.getProviderId());

            int rowsUpdated = pstmt.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println("Error updating provider: " + e.getMessage());
            return false;
        }
    }
    
    // Delete a service provider
    public boolean deleteProvider(int providerId) {

        String checkSql =
                "SELECT COUNT(*) FROM bookings b "
              + "JOIN provider_services ps "
              + "ON b.provider_service_id = ps.provider_service_id "
              + "WHERE ps.provider_id = ?";

        String deleteServicesSql =
                "DELETE FROM provider_services WHERE provider_id = ?";

        String deleteProviderSql =
                "DELETE FROM service_providers WHERE provider_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {
                // Check whether the provider has booking history
                try (PreparedStatement checkStmt =
                        conn.prepareStatement(checkSql)) {

                    checkStmt.setInt(1, providerId);

                    try (ResultSet rs = checkStmt.executeQuery()) {
                        if (rs.next() && rs.getInt(1) > 0) {
                            conn.rollback();
                            return false;
                        }
                    }
                }

                // Delete provider's service records
                try (PreparedStatement serviceStmt =
                        conn.prepareStatement(deleteServicesSql)) {

                    serviceStmt.setInt(1, providerId);
                    serviceStmt.executeUpdate();
                }

                // Delete provider
                try (PreparedStatement providerStmt =
                        conn.prepareStatement(deleteProviderSql)) {

                    providerStmt.setInt(1, providerId);

                    int rowsDeleted = providerStmt.executeUpdate();

                    if (rowsDeleted > 0) {
                        conn.commit();
                        return true;
                    } else {
                        conn.rollback();
                        return false;
                    }
                }

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Error deleting provider: "
                    + e.getMessage());

            return false;
        }
    }
    
    // Approve a service provider
    public boolean approveProvider(int providerId) {

        String sql = "UPDATE service_providers "
                   + "SET approval_status = 'APPROVED' "
                   + "WHERE provider_id = ? "
                   + "AND approval_status = 'PENDING'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, providerId);

            int rowsUpdated = pstmt.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println("Error approving provider: "
                    + e.getMessage());

            return false;
        }
    }
    
    // Reject a service provider
    public boolean rejectProvider(int providerId) {

        String sql = "UPDATE service_providers "
                   + "SET approval_status = 'REJECTED' "
                   + "WHERE provider_id = ? "
                   + "AND approval_status = 'PENDING'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, providerId);

            int rowsUpdated = pstmt.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println("Error rejecting provider: "
                    + e.getMessage());

            return false;
        }
    }
    
    // Deactivate a service provider
    public boolean deactivateProvider(int providerId) {

        String sql = "UPDATE service_providers "
                   + "SET approval_status = 'INACTIVE' "
                   + "WHERE provider_id = ? "
                   + "AND approval_status = 'APPROVED'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, providerId);

            int rowsUpdated = pstmt.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println("Error deactivating provider: "
                    + e.getMessage());

            return false;
        }
    }
    
    // Get all pending service providers
    public List<ServiceProvider> getPendingProviders() {

        List<ServiceProvider> providers = new ArrayList<>();

        String sql = "SELECT * FROM service_providers "
                   + "WHERE approval_status = 'PENDING'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                ServiceProvider provider = new ServiceProvider(
                        rs.getInt("provider_id"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("approval_status")
                );

                providers.add(provider);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving pending providers: "
                    + e.getMessage());
        }

        return providers;
    }

    // Register provider and service together
    public boolean registerProviderWithService(
            ServiceProvider provider,
            int categoryId,
            BigDecimal price) {

        String providerSql =
                "INSERT INTO service_providers "
                + "(full_name, phone, address, approval_status) "
                + "VALUES (?, ?, ?, 'PENDING')";

        String serviceSql =
                "INSERT INTO provider_services "
                + "(provider_id, category_id, price) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                int generatedProviderId;

                // Step 1: Insert provider
                try (PreparedStatement providerStmt =
                        conn.prepareStatement(
                                providerSql,
                                Statement.RETURN_GENERATED_KEYS
                        )) {

                    providerStmt.setString(
                            1, provider.getFullName()
                    );

                    providerStmt.setString(
                            2, provider.getPhone()
                    );

                    providerStmt.setString(
                            3, provider.getAddress()
                    );

                    providerStmt.executeUpdate();

                    // Retrieve generated provider ID
                    try (ResultSet rs =
                            providerStmt.getGeneratedKeys()) {

                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }

                        generatedProviderId = rs.getInt(1);
                    }
                }

                // Step 2: Insert provider service
                try (PreparedStatement serviceStmt =
                        conn.prepareStatement(serviceSql)) {

                    serviceStmt.setInt(1, generatedProviderId);
                    serviceStmt.setInt(2, categoryId);
                    serviceStmt.setBigDecimal(3, price);

                    serviceStmt.executeUpdate();
                }

                // Step 3: Save both operations
                conn.commit();

                return true;

            } catch (SQLException e) {

                conn.rollback();

                throw e;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error registering provider: " + e.getMessage()
            );

            return false;
        }
    }

}
