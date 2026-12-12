
package com.homeservice.homeservicebookingsystem.model;

public class Customer {

    // Private attributes
    private int customerId;
    private String fullName;
    private String phone;
    private String address;

    // Constructor
    public Customer(int customerId, String fullName,
                    String phone, String address) {

        this.customerId = customerId;
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // Setters
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

