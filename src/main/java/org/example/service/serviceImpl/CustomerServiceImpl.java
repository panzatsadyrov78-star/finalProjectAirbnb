package org.example.service.serviceImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Customer;
import org.example.repository.CustomerRepository;
import org.example.repository.repositoryImpl.CustomerRepositoryImpl;
import org.example.service.CustomerService;

import java.util.List;

public class CustomerServiceImpl implements CustomerService{
    private final CustomerRepository customerRepository= new CustomerRepositoryImpl();
    @Override
    public void createCustomer(Customer customer) {
        customerRepository.createCustomer(customer);


    }

    @Override
    public Customer getCustomerById(Long id) {
        return null;
    }

    @Override
    public List<Customer> getAllCustomer() {
        return List.of();
    }

    @Override
    public void updateCustomer(Long id, Customer customer) {

    }

    @Override
    public void deleteCustomer(Long id) {

    }
}
