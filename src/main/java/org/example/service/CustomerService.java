package org.example.service;

import org.example.entity.Customer;

import java.util.List;

public interface CustomerService {
    void createCustomer(Customer customer);
    Customer getCustomerById(Long id);
    List<Customer> getAllCustomer();
    void updateCustomer(Long id,Customer customer);
    void deleteCustomer(Long id);
}
