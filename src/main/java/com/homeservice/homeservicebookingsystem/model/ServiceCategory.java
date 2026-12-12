package com.homeservice.homeservicebookingsystem.model;

public class ServiceCategory {

    // Private attributes
    private int categoryId;
    private String categoryName;
    private String description;

    // Constructor
    public ServiceCategory(int categoryId,
                           String categoryName,
                           String description) {

        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.description = description;
    }

    // Getters
    public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    @Override
public String toString() {
    return categoryName;
}
}
