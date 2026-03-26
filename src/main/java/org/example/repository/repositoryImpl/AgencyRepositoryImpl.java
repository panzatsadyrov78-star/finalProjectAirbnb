package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Agency;
import org.example.repository.AgencyRepository;

import java.util.List;

public class AgencyRepositoryImpl implements AgencyRepository {

    @Override
    public void createAgency(Agency agency) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        if (!agency.getPhoneName().startsWith("+996") || agency.getPhoneName().length() != 13) {
            throw new RuntimeException("mistake phone number!");
        }else if(agency.getAddress()==null){
            throw new RuntimeException("add address");
        }
        entityManager.getTransaction().begin();
        entityManager.persist(agency);
        entityManager.getTransaction().commit();
        entityManager.close();



    }

    @Override
    public Agency getAgencyById(Long id) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();

        Agency agency = entityManager.find(Agency.class, id);

        entityManager.getTransaction().commit();
        entityManager.close();
        return agency;

    }

    @Override
    public List<Agency> getAllAgency() {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();

        List<Agency> agencies = entityManager
                .createQuery("select a from Agency a", Agency.class)
                .getResultList();

        entityManager.getTransaction().commit();
        entityManager.close();
        return agencies;
    }

    @Override
    public void updateAgency(Long id, Agency newAgency) {
        EntityManager entityManager= HibernateConfig.getEntityManager();

        entityManager.getTransaction().begin();

        Agency agency = entityManager.find(Agency.class, id);

            agency.setName(newAgency.getName());
            agency.setPhoneName(newAgency.getPhoneName());

            entityManager.merge(agency);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public void deleteAgency(Long id) {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Agency agency=entityManager.find(Agency.class,id);
        entityManager.remove(agency);
        entityManager.getTransaction().commit();
        entityManager.close();


    }


  //  Ар бир регион жана ошол региондун агентсволары баары чыксын Map<String, List<Agency>> groupByRegion.
    @Override
    public List<Object[]> groupByRegionRaw() {
        EntityManager entityManager= HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();

        List<Object[]> result = entityManager.createQuery(
                "select a.address.region, a from Agency a",
                Object[].class
        ).getResultList();

        entityManager.getTransaction().commit();

        return result;

    }


}
