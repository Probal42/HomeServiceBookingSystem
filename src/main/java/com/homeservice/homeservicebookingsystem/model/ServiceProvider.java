package com.homeservice.homeservicebookingsystem.model;

public class ServiceProvider {

    // 1. Private attributes
    private int providerId;
    private String fullName;
    private String phone;
    private String address;
    private String approvalStatus;

    // 2. Constructor
    public ServiceProvider(int providerId, String fullName,
        String phone, String address,
        String approvalStatus) {

        this.providerId = providerId;
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
        this.approvalStatus = approvalStatus;
    }

    // 3. Getters
    public int getProviderId() {
        return providerId;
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

    public String getApprovalStatus() {
        return approvalStatus;
    }

    // 4. Setters
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
}
