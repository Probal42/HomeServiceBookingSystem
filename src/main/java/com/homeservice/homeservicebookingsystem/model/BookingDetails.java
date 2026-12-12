
package com.homeservice.homeservicebookingsystem.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class BookingDetails {

    private int bookingId;
    private String customerName;
    private String customerPhone;
    private String providerName;
    private String serviceName;
    private LocalDate bookingDate;
    private LocalTime bookingTime;
    private BigDecimal totalAmount;
    private String status;

    public BookingDetails(
            int bookingId,
            String customerName,
            String customerPhone,
            String providerName,
            String serviceName,
            LocalDate bookingDate,
            LocalTime bookingTime,
            BigDecimal totalAmount,
            String status) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.providerName = providerName;
        this.serviceName = serviceName;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getServiceName() {
        return serviceName;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public LocalTime getBookingTime() {
        return bookingTime;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }
}
