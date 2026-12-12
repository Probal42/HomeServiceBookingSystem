
package com.homeservice.homeservicebookingsystem.controller;

import com.homeservice.homeservicebookingsystem.dao.CustomerDAO;
import com.homeservice.homeservicebookingsystem.model.Customer;

import java.util.List;

public class CustomerController {

    private final CustomerDAO customerDAO = new CustomerDAO();


public boolean registerCustomer(Customer customer) {

    if (customer == null
            || customer.getFullName() == null
            || customer.getFullName().trim().isEmpty()
            || customer.getPhone() == null
            || customer.getPhone().trim().isEmpty()
            || customer.getAddress() == null
            || customer.getAddress().trim().isEmpty()) {

        return false;
    }

    return customerDAO.addCustomer(customer);
}
public int registerCustomerAndGetId(Customer customer) {

    if (customer == null
            || customer.getFullName() == null
            || customer.getFullName().trim().isEmpty()
            || customer.getPhone() == null
            || customer.getPhone().trim().isEmpty()
            || customer.getAddress() == null
            || customer.getAddress().trim().isEmpty()) {

        return -1;
    }

    return customerDAO.addCustomerAndGetId(customer);
}
public Customer getCustomerById(int customerId) {

    if (customerId <= 0) {
        return null;
    }

    return customerDAO.getCustomerById(customerId);
}

public List<Customer> getAllCustomers() {

    return customerDAO.getAllCustomers();
}

public boolean updateCustomer(Customer customer) {

    if (customer == null
            || customer.getCustomerId() <= 0
            || customer.getFullName() == null
            || customer.getFullName().trim().isEmpty()
            || customer.getPhone() == null
            || customer.getPhone().trim().isEmpty()
            || customer.getAddress() == null
            || customer.getAddress().trim().isEmpty()) {

        return false;
    }

    return customerDAO.updateCustomer(customer);
}

public boolean deleteCustomer(int customerId) {

    if (customerId <= 0) {
        return false;
    }

    return customerDAO.deleteCustomer(customerId);
}

}
