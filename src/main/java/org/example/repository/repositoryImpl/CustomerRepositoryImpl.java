package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Customer;
import org.example.repository.CustomerRepository;

import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository {
    private final EntityManager entityManager=HibernateConfig.getEntityManager();

    @Override
    public void createCustomer(Customer customer) {

        entityManager.getTransaction().begin();
        entityManager.persist(customer);
        entityManager.getTransaction().commit();
        entityManager.close();
    }
    @Override
    public Customer getCustomerById(Long id) {
        entityManager.getTransaction().begin();
       Customer customer=entityManager.find(Customer.class,id);
       entityManager.getTransaction().commit();
       entityManager.close();
       return customer;

    }

    @Override
    public List<Customer> getAllCustomer() {

        entityManager.getTransaction().begin();
        List<Customer>customers=entityManager
                .createQuery("select c from Customer c", Customer.class)
                .getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return customers;
    }

    @Override
    public void updateCustomer(Long id, Customer newCustomer) {

        entityManager.getTransaction().begin();
        Customer customer1=entityManager.find(Customer.class,id);
        customer1.setFirstName(newCustomer.getFirstName());
        customer1.setLastName(newCustomer.getLastName());
        customer1.setEmail(newCustomer.getEmail());
        customer1.setDateOfBirth(newCustomer.getDateOfBirth());
        customer1.setGender(newCustomer.getGender());
        customer1.setNationality(newCustomer.getNationality());
        customer1.setFamilyStatus(newCustomer.getFamilyStatus());
        entityManager.merge(customer1);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public void deleteCustomer(Long id) {
        entityManager.getTransaction().begin();
        Customer customer=entityManager.find(Customer.class,id);
        entityManager.remove(customer);
        entityManager.getTransaction().commit();
        entityManager.close();


    }
}
