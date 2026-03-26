package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Owner;
import org.example.repository.OwnerRepository;

import java.util.List;



public class OwnerRepositoryImpl implements OwnerRepository {
    private final EntityManager entityManager= HibernateConfig.getEntityManager();
    @Override
    public void createOwner(Owner owner) {
        entityManager.getTransaction().begin();
        entityManager.persist(owner);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public Owner getOwnerById(Long id) {
        entityManager.getTransaction().begin();
        Owner owner=entityManager.find(Owner.class,id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return owner;
    }


    @Override
    public List<Owner> getAllOwner() {
        entityManager.getTransaction().begin();
        List<Owner>owners=entityManager
                .createQuery("select o from Owner o", Owner.class)
                .getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();


        return owners;
    }

    @Override
    public void updateOwner(Long id, Owner newOwner) {
        entityManager.getTransaction().begin();
        Owner owner1=entityManager.find(Owner.class,id);
        owner1.setFirstName (newOwner.getFirstName());
        owner1.setLastName(newOwner.getLastName());
        owner1.setEmail(newOwner.getEmail());
        owner1.setDateOfBirth(newOwner.getDateOfBirth());
        owner1.setGender(newOwner.getGender());
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public void deleteOwner(Long id) {
        entityManager.getTransaction().begin();
        Owner owner=entityManager.find(Owner.class,id);
        entityManager.remove(owner);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
}
