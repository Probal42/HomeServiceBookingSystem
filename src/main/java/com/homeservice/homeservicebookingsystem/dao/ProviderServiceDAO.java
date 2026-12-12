
package com.homeservice.homeservicebookingsystem.dao;

import com.homeservice.homeservicebookingsystem.database.DBConnection;
import com.homeservice.homeservicebookingsystem.model.ProviderService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class ProviderServiceDAO {

    
    // Add a service offered by a provider
    public boolean addProviderService(ProviderService providerService) {

        String sql = "INSERT INTO provider_services "
                   + "(provider_id, category_id, price) "
                   + "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, providerService.getProviderId());
            pstmt.setInt(2, providerService.getCategoryId());
            pstmt.setBigDecimal(3, providerService.getPrice());

            int rowsInserted = pstmt.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println("Error adding provider service: "
                    + e.getMessage());

            return false;
        }
    }

    
    // Get all services offered by a specific provider
    public List<ProviderService> getServicesByProviderId(int providerId) {

        List<ProviderService> services = new ArrayList<>();

        String sql = "SELECT * FROM provider_services "
                   + "WHERE provider_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, providerId);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    ProviderService service = new ProviderService(
                            rs.getInt("provider_service_id"),
                            rs.getInt("provider_id"),
                            rs.getInt("category_id"),
                            rs.getBigDecimal("price")
                    );

                    services.add(service);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving provider services: "
                    + e.getMessage());
        }

        return services;
    }
    
    // Update the price of a provider's service
    public boolean updateProviderServicePrice(
            int providerServiceId, BigDecimal newPrice) {

        String sql = "UPDATE provider_services "
                   + "SET price = ? "
                   + "WHERE provider_service_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setBigDecimal(1, newPrice);
            pstmt.setInt(2, providerServiceId);

            int rowsUpdated = pstmt.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println("Error updating service price: "
                    + e.getMessage());

            return false;
        }
    }
    
public List<ProviderService> getAllProviderServices() {

    List<ProviderService> services = new ArrayList<>();

    String sql = "SELECT * FROM provider_services";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {

            ProviderService service = new ProviderService(
                    rs.getInt("provider_service_id"),
                    rs.getInt("provider_id"),
                    rs.getInt("category_id"),
                    rs.getBigDecimal("price")
            );

            services.add(service);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return services;
}

public List<ProviderService> getServicesByCategoryId(int categoryId) {

    List<ProviderService> services = new ArrayList<>();

    String sql = "SELECT * FROM provider_services WHERE category_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, categoryId);

        try (ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                ProviderService service = new ProviderService(
                        rs.getInt("provider_service_id"),
                        rs.getInt("provider_id"),
                        rs.getInt("category_id"),
                        rs.getBigDecimal("price")
                );

                services.add(service);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return services;
}

public boolean deleteProviderService(int providerServiceId) {

    String sql = "DELETE FROM provider_services WHERE provider_service_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, providerServiceId);

        int rowsAffected = pstmt.executeUpdate();

        return rowsAffected > 0;

    } catch (SQLException e) {
        System.out.println("Could not delete service: " + e.getMessage());
        return false;
    }
}

public ProviderService getProviderServiceById(int providerServiceId) {

    String sql = "SELECT * FROM provider_services "
               + "WHERE provider_service_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, providerServiceId);

        try (ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {

                return new ProviderService(
                        rs.getInt("provider_service_id"),
                        rs.getInt("provider_id"),
                        rs.getInt("category_id"),
                        rs.getBigDecimal("price")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

}

