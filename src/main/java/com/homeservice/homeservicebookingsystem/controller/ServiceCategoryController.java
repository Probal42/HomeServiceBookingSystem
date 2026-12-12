package com.homeservice.homeservicebookingsystem.controller;

import com.homeservice.homeservicebookingsystem.dao.ServiceCategoryDAO;
import com.homeservice.homeservicebookingsystem.model.ServiceCategory;

import java.util.List;

public class ServiceCategoryController {

    private final ServiceCategoryDAO categoryDAO =
            new ServiceCategoryDAO();

public boolean addCategory(ServiceCategory category) {

    if (category == null
            || category.getCategoryName() == null
            || category.getCategoryName().trim().isEmpty()) {

        return false;
    }

    return categoryDAO.addCategory(category);
}

public List<ServiceCategory> getAllCategories() {

    return categoryDAO.getAllCategories();
}

public boolean updateCategory(ServiceCategory category) {

    if (category == null
            || category.getCategoryId() <= 0
            || category.getCategoryName() == null
            || category.getCategoryName().trim().isEmpty()) {

        return false;
    }

    return categoryDAO.updateCategory(category);
}

public boolean deleteCategory(int categoryId) {

    if (categoryId <= 0) {
        return false;
    }

    return categoryDAO.deleteCategory(categoryId);
}

}
