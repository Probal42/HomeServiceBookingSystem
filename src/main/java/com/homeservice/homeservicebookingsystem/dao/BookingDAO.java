package com.homeservice.homeservicebookingsystem.dao;

import com.homeservice.homeservicebookingsystem.database.DBConnection;
import com.homeservice.homeservicebookingsystem.model.Booking;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import com.homeservice.homeservicebookingsystem.model.BookingDetails;
import java.time.LocalTime;
public class BookingDAO {

public int addBooking(Booking booking) {

    String sql = "INSERT INTO bookings "
            + "(customer_id, provider_service_id, booking_date, "
            + "booking_time, service_address, instructions, "
            + "total_amount) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

        pstmt.setInt(1, booking.getCustomerId());
        pstmt.setInt(2, booking.getProviderServiceId());
        pstmt.setDate(3, java.sql.Date.valueOf(booking.getBookingDate()));
        pstmt.setTime(4, java.sql.Time.valueOf(booking.getBookingTime()));
        pstmt.setString(5, booking.getServiceAddress());
        pstmt.setString(6, booking.getInstructions());
        pstmt.setBigDecimal(7, booking.getTotalAmount());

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

public Booking getBookingById(int bookingId) {

    String sql = "SELECT * FROM bookings WHERE booking_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, bookingId);

        try (ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {

                Booking booking = new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("provider_service_id"),
                        rs.getDate("booking_date").toLocalDate(),
                        rs.getTime("booking_time").toLocalTime(),
                        rs.getString("service_address"),
                        rs.getString("instructions"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );

                return booking;
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

public List<Booking> getAllBookings() {

    List<Booking> bookings = new ArrayList<>();

    String sql = "SELECT * FROM bookings ORDER BY created_at DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {

            Booking booking = new Booking(
                    rs.getInt("booking_id"),
                    rs.getInt("customer_id"),
                    rs.getInt("provider_service_id"),
                    rs.getDate("booking_date").toLocalDate(),
                    rs.getTime("booking_time").toLocalTime(),
                    rs.getString("service_address"),
                    rs.getString("instructions"),
                    rs.getBigDecimal("total_amount"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at").toLocalDateTime()
            );

            bookings.add(booking);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookings;
}

public List<Booking> getBookingsByCustomerId(int customerId) {

    List<Booking> bookings = new ArrayList<>();

    String sql = "SELECT * FROM bookings "
            + "WHERE customer_id = ? "
            + "ORDER BY created_at DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, customerId);

        try (ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Booking booking = new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("provider_service_id"),
                        rs.getDate("booking_date").toLocalDate(),
                        rs.getTime("booking_time").toLocalTime(),
                        rs.getString("service_address"),
                        rs.getString("instructions"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );

                bookings.add(booking);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookings;
}

public List<Booking> getBookingsByProviderServiceId(int providerServiceId) {

    List<Booking> bookings = new ArrayList<>();

    String sql = "SELECT * FROM bookings "
            + "WHERE provider_service_id = ? "
            + "ORDER BY created_at DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, providerServiceId);

        try (ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Booking booking = new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("provider_service_id"),
                        rs.getDate("booking_date").toLocalDate(),
                        rs.getTime("booking_time").toLocalTime(),
                        rs.getString("service_address"),
                        rs.getString("instructions"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );

                bookings.add(booking);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookings;
}

public boolean updateBookingStatus(int bookingId, String status) {

    String sql = "UPDATE bookings SET status = ? "
            + "WHERE booking_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, status);
        pstmt.setInt(2, bookingId);

        int rowsAffected = pstmt.executeUpdate();

        return rowsAffected > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean cancelBooking(int bookingId) {

    String sql = "UPDATE bookings SET status = 'CANCELLED' "
            + "WHERE booking_id = ? AND status = 'PENDING'";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, bookingId);

        int rowsAffected = pstmt.executeUpdate();

        return rowsAffected > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public List<Booking> getBookingsByStatus(String status) {

    List<Booking> bookings = new ArrayList<>();

    String sql = "SELECT * FROM bookings "
            + "WHERE status = ? "
            + "ORDER BY created_at DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, status);

        try (ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Booking booking = new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("provider_service_id"),
                        rs.getDate("booking_date").toLocalDate(),
                        rs.getTime("booking_time").toLocalTime(),
                        rs.getString("service_address"),
                        rs.getString("instructions"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );

                bookings.add(booking);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookings;
}

public List<Booking> getBookingsByDate(LocalDate date) {

    List<Booking> bookings = new ArrayList<>();

    String sql = "SELECT * FROM bookings "
            + "WHERE booking_date = ? "
            + "ORDER BY booking_time ASC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setDate(1, java.sql.Date.valueOf(date));

        try (ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Booking booking = new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("provider_service_id"),
                        rs.getDate("booking_date").toLocalDate(),
                        rs.getTime("booking_time").toLocalTime(),
                        rs.getString("service_address"),
                        rs.getString("instructions"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );

                bookings.add(booking);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookings;
}

public List<Booking> getPendingBookings() {

    List<Booking> bookings = new ArrayList<>();

    String sql = "SELECT * FROM bookings "
            + "WHERE status = 'PENDING' "
            + "ORDER BY created_at ASC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {

            Booking booking = new Booking(
                    rs.getInt("booking_id"),
                    rs.getInt("customer_id"),
                    rs.getInt("provider_service_id"),
                    rs.getDate("booking_date").toLocalDate(),
                    rs.getTime("booking_time").toLocalTime(),
                    rs.getString("service_address"),
                    rs.getString("instructions"),
                    rs.getBigDecimal("total_amount"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at").toLocalDateTime()
            );

            bookings.add(booking);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookings;
}

public List<Booking> getBookingsByProviderId(int providerId) {

    List<Booking> bookings = new ArrayList<>();

    String sql = "SELECT b.* FROM bookings b "
            + "INNER JOIN provider_services ps "
            + "ON b.provider_service_id = ps.provider_service_id "
            + "WHERE ps.provider_id = ? "
            + "ORDER BY b.created_at DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, providerId);

        try (ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Booking booking = new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("provider_service_id"),
                        rs.getDate("booking_date").toLocalDate(),
                        rs.getTime("booking_time").toLocalTime(),
                        rs.getString("service_address"),
                        rs.getString("instructions"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );

                bookings.add(booking);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookings;
}
public List<BookingDetails> getAllBookingDetails() {

    List<BookingDetails> bookings = new ArrayList<>();

    String sql = "SELECT "
            + "b.booking_id, "
            + "c.full_name AS customer_name, "
            + "c.phone AS customer_phone, "
            + "sp.full_name AS provider_name, "
            + "sc.category_name AS service_name, "
            + "b.booking_date, "
            + "b.booking_time, "
            + "b.total_amount, "
            + "b.status "
            + "FROM bookings b "
            + "INNER JOIN customers c "
            + "ON b.customer_id = c.customer_id "
            + "INNER JOIN provider_services ps "
            + "ON b.provider_service_id = ps.provider_service_id "
            + "INNER JOIN service_providers sp "
            + "ON ps.provider_id = sp.provider_id "
            + "INNER JOIN service_categories sc "
            + "ON ps.category_id = sc.category_id "
            + "ORDER BY b.created_at DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {

            BookingDetails details = new BookingDetails(
                    rs.getInt("booking_id"),
                    rs.getString("customer_name"),
                    rs.getString("customer_phone"),
                    rs.getString("provider_name"),
                    rs.getString("service_name"),
                    rs.getDate("booking_date").toLocalDate(),
                    rs.getTime("booking_time").toLocalTime(),
                    rs.getBigDecimal("total_amount"),
                    rs.getString("status")
            );

            bookings.add(details);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookings;
}
}
