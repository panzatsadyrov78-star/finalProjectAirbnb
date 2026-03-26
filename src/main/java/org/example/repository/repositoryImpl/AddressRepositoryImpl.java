package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Address;
import org.example.entity.Agency;
import org.example.repository.AddressRepository;

import java.util.List;

public class AddressRepositoryImpl implements AddressRepository {


    @Override
    public Address getAddressById(Long id) {
        EntityManager entityManager= HibernateConfig.getEntityManager();

        entityManager.getTransaction().begin();
        Address address = entityManager.find(Address.class, id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return address;
    }

    @Override
    public List<Address> getAllAddress() {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        List<Address> addresses =
                entityManager.createQuery("select a from Address a", Address.class)
                        .getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return addresses;
    }

    @Override
    public void updateAddress(Long id, Address newAddress) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Address address = entityManager.find(Address.class, id);
            address.setStreet(newAddress.getStreet());
            address.setCity(newAddress.getCity());
            address.setRegion(newAddress.getRegion());
            entityManager.merge(address);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public void deleteAddress(Long id) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Address address = entityManager.find(Address.class, id);
            entityManager.remove(address);
        entityManager.getTransaction().commit();
        entityManager.close();


    }

    @Override
    public void getAddressByAgency(Long agencyId) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();

        List<Address> addresses = entityManager.createQuery(
                        "select a from Address a where a.agency.id = :agencyId",
                        Address.class)
                .setParameter("agencyId", agencyId)
                .getResultList();

        addresses.forEach(System.out::println);

        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public List<Address> getAllWithAgency() {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();

        List<Address> addresses = entityManager.createQuery(
                        "select a from Address a join fetch a.agency",
                        Address.class)
                .getResultList();

        entityManager.getTransaction().commit();
        entityManager.close();
        return addresses;


    }
//     Бир метод ар бир адрести агенствосу менен чыгарсын.
    @Override
    public void assignAddressToAgency(Long agencyId, Long addressId) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Address address=entityManager.find(Address.class,addressId);
        Agency agency=entityManager.find(Agency.class,agencyId);
        address.setAgency(agency);
        agency.setAddress(address);
//        обновление кылабыз.таргет обекте дагы обновление кылышыбыз керек.
        entityManager.merge(address);
        entityManager.getTransaction().commit();
        entityManager.close();



    }

    @Override
    public Long countAddressByCity(String city) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();

        Long count = entityManager.createQuery(
                        "select count(a) from Agency a where a.address.city = :city",
                        Long.class)
                .setParameter("city", city)
                .getSingleResult();

        entityManager.getTransaction().commit();

        return count;

        }

    }

