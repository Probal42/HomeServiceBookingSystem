package com.homeservice.homeservicebookingsystem.dao;

import com.homeservice.homeservicebookingsystem.database.DBConnection;
import com.homeservice.homeservicebookingsystem.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

public boolean addCustomer(Customer customer) {

    String sql = "INSERT INTO customers "
            + "(full_name, phone, address) VALUES (?, ?, ?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, customer.getFullName());
        pstmt.setString(2, customer.getPhone());
        pstmt.setString(3, customer.getAddress());

        int rowsAffected = pstmt.executeUpdate();

        return rowsAffected > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public int addCustomerAndGetId(Customer customer) {

    String sql = "INSERT INTO customers "
            + "(full_name, phone, address) VALUES (?, ?, ?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(
                 sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

        pstmt.setString(1, customer.getFullName());
        pstmt.setString(2, customer.getPhone());
        pstmt.setString(3, customer.getAddress());

        int rowsAffected = pstmt.executeUpdate();

        if (rowsAffected > 0) {
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return -1;
}

public Customer getCustomerById(int customerId) {

    String sql = "SELECT * FROM customers WHERE customer_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, customerId);

        try (ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {

                Customer customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("address")
                );

                return customer;
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

public List<Customer> getAllCustomers() {

    List<Customer> customers = new ArrayList<>();

    String sql = "SELECT * FROM customers";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {

            Customer customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("full_name"),
                    rs.getString("phone"),
                    rs.getString("address")
            );

            customers.add(customer);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return customers;
}

public boolean updateCustomer(Customer customer) {

    String sql = "UPDATE customers SET "
            + "full_name = ?, phone = ?, address = ? "
            + "WHERE customer_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, customer.getFullName());
        pstmt.setString(2, customer.getPhone());
        pstmt.setString(3, customer.getAddress());
        pstmt.setInt(4, customer.getCustomerId());

        int rowsAffected = pstmt.executeUpdate();

        return rowsAffected > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean deleteCustomer(int customerId) {

    String sql = "DELETE FROM customers WHERE customer_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, customerId);

        int rowsAffected = pstmt.executeUpdate();

        return rowsAffected > 0;

    } catch (SQLException e) {
        System.out.println("Could not delete customer: " + e.getMessage());
        return false;
    }
}

}
