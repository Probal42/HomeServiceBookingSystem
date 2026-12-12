
package com.homeservice.homeservicebookingsystem.model;

import java.math.BigDecimal;

public class ProviderService {

    // Private attributes
    private int providerServiceId;
    private int providerId;
    private int categoryId;
    private BigDecimal price;

    // Constructor
    public ProviderService(int providerServiceId,
                           int providerId,
                           int categoryId,
                           BigDecimal price) {

        this.providerServiceId = providerServiceId;
        this.providerId = providerId;
        this.categoryId = categoryId;
        this.price = price;
    }

    // Getters
    public int getProviderServiceId() {
        return providerServiceId;
    }

    public int getProviderId() {
        return providerId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    // Setters
    public void setProviderId(int providerId) {
        this.providerId = providerId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
