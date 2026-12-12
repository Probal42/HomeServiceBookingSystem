
package com.homeservice.homeservicebookingsystem.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Booking {

    // Private attributes
    private int bookingId;
    private int customerId;
    private int providerServiceId;

    private LocalDate bookingDate;
    private LocalTime bookingTime;

    private String serviceAddress;
    private String instructions;

    private BigDecimal totalAmount;
    private String status;

    private LocalDateTime createdAt;

    // Constructor
    public Booking(int bookingId,
                   int customerId,
                   int providerServiceId,
                   LocalDate bookingDate,
                   LocalTime bookingTime,
                   String serviceAddress,
                   String instructions,
                   BigDecimal totalAmount,
                   String status,
                   LocalDateTime createdAt) {

        this.bookingId = bookingId;
        this.customerId = customerId;
        this.providerServiceId = providerServiceId;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.serviceAddress = serviceAddress;
        this.instructions = instructions;
        this.totalAmount = totalAmount;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters
    public int getBookingId() {
        return bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getProviderServiceId() {
        return providerServiceId;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public LocalTime getBookingTime() {
        return bookingTime;
    }

    public String getServiceAddress() {
        return serviceAddress;
    }

    public String getInstructions() {
        return instructions;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public void setBookingTime(LocalTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public void setServiceAddress(String serviceAddress) {
        this.serviceAddress = serviceAddress;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
