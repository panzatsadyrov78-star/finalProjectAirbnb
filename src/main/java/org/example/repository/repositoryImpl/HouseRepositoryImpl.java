package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.House;
import org.example.repository.HouseRepository;

import java.util.List;

public class HouseRepositoryImpl implements HouseRepository {
    private final EntityManager entityManager= HibernateConfig.getEntityManager();
    @Override
    public void createHouse(House house) {
        entityManager.getTransaction().begin();
        entityManager.persist(house);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public House getHouseById(Long id) {
        entityManager.getTransaction().begin();
       House house= entityManager.find(House.class,id);
       entityManager.getTransaction().commit();
       entityManager.close();
        return house;
    }

    @Override
    public List<House> getAllHouse() {
        entityManager.getTransaction().begin();
        List<House>houses=entityManager
                .createQuery("select h from House h",House.class)
                .getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return houses;
    }

    @Override
    public void updateHouse(Long id, House newHouse) {
        entityManager.getTransaction().begin();
        House house1=entityManager.find(House.class,id);
        house1.setHouseType(newHouse.getHouseType());
        house1.setPrice(newHouse.getPrice());
        house1.setRating(newHouse.getRating());
        house1.setDescription(newHouse.getDescription());
        house1.setRoom(newHouse.getRoom());
        house1.setFurniture(newHouse.isFurniture());
        entityManager.getTransaction().commit();
        entityManager.close();



    }

    @Override
    public void deleteHouse(Long id) {
        entityManager.getTransaction().begin();
       House house= entityManager.find(House.class,id);
       entityManager.remove(house);
       entityManager.getTransaction().commit();
       entityManager.close();

    }
}
