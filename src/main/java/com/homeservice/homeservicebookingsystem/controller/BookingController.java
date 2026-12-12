package com.homeservice.homeservicebookingsystem.controller;

import com.homeservice.homeservicebookingsystem.dao.BookingDAO;
import com.homeservice.homeservicebookingsystem.model.Booking;
import com.homeservice.homeservicebookingsystem.model.BookingDetails;
import java.time.LocalDate;
import java.util.List;

public class BookingController {

    private final BookingDAO bookingDAO = new BookingDAO();

public int createBooking(Booking booking) {

    if (booking == null
            || booking.getCustomerId() <= 0
            || booking.getProviderServiceId() <= 0
            || booking.getBookingDate() == null
            || booking.getBookingDate().isBefore(LocalDate.now())
            || booking.getBookingTime() == null
            || booking.getServiceAddress() == null
            || booking.getServiceAddress().trim().isEmpty()
            || booking.getTotalAmount() == null
            || booking.getTotalAmount().compareTo(
                    java.math.BigDecimal.ZERO) < 0) {

        return -1;
    }

    return bookingDAO.addBooking(booking);
}

public Booking getBookingById(int bookingId) {

    if (bookingId <= 0) {
        return null;
    }

    return bookingDAO.getBookingById(bookingId);
}

public List<Booking> getAllBookings() {

    return bookingDAO.getAllBookings();
}

public List<Booking> getBookingsByCustomerId(int customerId) {

    if (customerId <= 0) {
        return new java.util.ArrayList<>();
    }

    return bookingDAO.getBookingsByCustomerId(customerId);
}

public List<Booking> getBookingsByProviderId(int providerId) {

    if (providerId <= 0) {
        return new java.util.ArrayList<>();
    }

    return bookingDAO.getBookingsByProviderId(providerId);
}

public boolean acceptBooking(int bookingId) {

    if (bookingId <= 0) {
        return false;
    }

    Booking booking = bookingDAO.getBookingById(bookingId);

    if (booking == null
            || !"PENDING".equals(booking.getStatus())) {
        return false;
    }

    return bookingDAO.updateBookingStatus(
            bookingId, "ACCEPTED");
}

public boolean rejectBooking(int bookingId) {

    if (bookingId <= 0) {
        return false;
    }

    Booking booking = bookingDAO.getBookingById(bookingId);

    if (booking == null
            || !"PENDING".equals(booking.getStatus())) {
        return false;
    }

    return bookingDAO.updateBookingStatus(
            bookingId, "REJECTED");
}

public boolean cancelBooking(int bookingId) {

    if (bookingId <= 0) {
        return false;
    }

    return bookingDAO.cancelBooking(bookingId);
}

public List<Booking> getPendingBookings() {

    return bookingDAO.getPendingBookings();
}

public List<Booking> getBookingsByDate(LocalDate date) {

    if (date == null) {
        return new java.util.ArrayList<>();
    }

    return bookingDAO.getBookingsByDate(date);
}

public boolean completeBooking(int bookingId) {

    if (bookingId <= 0) {
        return false;
    }

    Booking booking = bookingDAO.getBookingById(bookingId);

    if (booking == null
            || !"ACCEPTED".equals(booking.getStatus())) {
        return false;
    }

    return bookingDAO.updateBookingStatus(
            bookingId, "COMPLETED");
}

public List<Booking> getBookingsByStatus(String status) {

    if (status == null
            || status.trim().isEmpty()) {
        return new java.util.ArrayList<>();
    }

    String normalizedStatus = status.trim().toUpperCase();

    if (!normalizedStatus.equals("PENDING")
            && !normalizedStatus.equals("ACCEPTED")
            && !normalizedStatus.equals("REJECTED")
            && !normalizedStatus.equals("COMPLETED")
            && !normalizedStatus.equals("CANCELLED")) {

        return new java.util.ArrayList<>();
    }

    return bookingDAO.getBookingsByStatus(normalizedStatus);
}

public List<Booking> getBookingsByProviderServiceId(
        int providerServiceId) {

    if (providerServiceId <= 0) {
        return new java.util.ArrayList<>();
    }

    return bookingDAO.getBookingsByProviderServiceId(
            providerServiceId);
}
public List<BookingDetails> getAllBookingDetails() {
    return bookingDAO.getAllBookingDetails();
}
}
