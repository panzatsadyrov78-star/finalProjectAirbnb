package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.config.HibernateConfig;
import org.example.entity.*;
import org.example.enums.Gender;
import org.example.repository.RentInfoRepository;
import org.example.repository.repositoryImpl.RentInfoRepositoryImpl;
import org.example.service.AddressService;
import org.example.service.AgencyService;
import org.example.service.CustomerService;
import org.example.service.OwnerService;
import org.example.service.serviceImpl.AddressServiceImpl;
import org.example.service.serviceImpl.AgencyServiceImpl;
import org.example.service.serviceImpl.CustomerServiceImpl;
import org.example.service.serviceImpl.OwnerServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;



/**
 * Hello world!
 *
 */
public class   App
{
    public static void main( String[] args ) {
        System.out.println(HibernateConfig.getEntityManager());
        AgencyService agencyService=new AgencyServiceImpl();
        OwnerService ownerService=new OwnerServiceImpl();
        AddressService addressService=new AddressServiceImpl();
     CustomerService customerService=new CustomerServiceImpl();
//       agencyService.createAgency(new Agency("Avangard","+996555010203 ",new Address("Bishkek","Chuy","Ahunbyev 120")));



//        Agency agency = new Agency();
//        agency.setName("Elite House");
//        agency.setPhoneName("+996700123456");
//        agency.setAddress(new Address("Balykchi", "Isik_kol","Karalaev"));
//        Agency agency1=new Agency();
//        agency1.setName("Imperial");
//        agency1.setPhoneName("+996555152535");
//        agency1.setAddress(new Address("Bishkek","Chi","Chi"));
//        Agency agency2=new Agency();
//        agency2.setName("KG group");
//        agency2.setPhoneName("+996500331323");
//        agency2.setAddress(new Address("Kara-Balta","Chi","Kojomkul"));
//        Agency agency3=new Agency();
//        agency3.setName("Avangard");
//        agency3.setPhoneName("+996500321333");
//        agency3.setAddress(new Address("Karakol", "Isik-Kol","Karasaev"));
//        Agency agency4=new Agency();
//        agency4.setName("Bishkek kurulush");
//        agency4.setPhoneName("+996700321321");
//        agency4.setAddress(new Address("Tokmok","Chi","Manap-byi"));
//        Agency agency6 = new Agency();
//        agency6.setName("Bishkek KG");
//        agency6.setPhoneName("+996709321321");
//        agency6.setAddress(new Address("Bishkek","Manas","Manap-byi"));
//        agencyService.createAgency(agency6);

//        List<Agency>agencies= List.of(agency,agency1,agency2,agency3,agency4);
//        for(Agency a:agencies){
//            agencyService.createAgency(a);
//        }
//        System.out.println("Agency saved ");
//

//        таблицадагы маалыматты массивге салып очурдум.
//        List<Long>numbers=List.of(1L,2L,3L,4L,5L,6L);
//        for(Long l:numbers){
//            agencyService.deleteAgency(l);

//    owner сакталды маани берилди
        EntityManager entityManager = HibernateConfig.getEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        try {
            entityTransaction.begin();

        Owner o1=new Owner("Панзат","Садыров","PanzatSadyrov@gmail.com", LocalDate.of(1979,4,2), Gender.MALE);
        Owner o2=new Owner("Munar","Toktobaev","Munar@gmail.com", LocalDate.of(2007,3,1), Gender.MALE);
        Owner o3=new Owner("Timur","Kyrgyibekov","T@gmail.com", LocalDate.of(2009,5,9), Gender.MALE);
        Owner o4=new Owner("Sapargul","Koshalieva","S@gmail.com", LocalDate.of(2009,3,8), Gender.FEMALE);
        List<Owner>owners=List.of(o1,o2,o3,o4);
        for(Owner o:owners){
            entityManager.persist(o);
        }
            entityTransaction.commit();
            System.out.println(" Owners  сакталды!");
        } catch (Exception e) {
            if (entityTransaction.isActive()) entityTransaction.rollback();
            e.printStackTrace();
        } finally {
            entityManager.close();
        }
    }
    //--------------------/----/------------------
//////     assing метод учун address менен agencyни кошуп атам.
//        addressService.createAddress(new Address("Balyrchi","Isir_Kol","Karalaev"));
//        agencyService.createAgency(new Agency("Avangard","996500321333"));
//        addressService.assignAddressToAgency(agencyId 2L,addressId 5L);

        //       Колдонуучу бир шаардын атын жазса ошол шаарда канча агентсво бар экенин эсептеп чыгарсын
 //       String city = "Bishkek";
//        Long count = addressService.countAddressByCity(city);
//        System.out.println(city + " шаарында агентстволор саны: " + count);


// Ар бир регион жана ошол региондун агентсволары баары чыксын Map<String, List<Agency>> groupByRegion.
//        Map<String, List<Agency>> map = agencyService.groupByRegion();
//        for (Map.Entry<String, List<Agency>> entry : map.entrySet()) {
//            System.out.println("Region: " + entry.getKey());
//
//            for (Agency agency : entry.getValue()) {
//                System.out.println("   " + agency.getName());
//            }
//        }
RentInfoRepository rentInfoRepository = new RentInfoRepositoryImpl();

    //  1. Эки датанын ортосундагы checkout болгон RentInfo
    LocalDate startDate = LocalDate.of(2024, 1, 1);
    LocalDate endDate = LocalDate.of(2024, 12, 31);

    List<RentInfo> rentInfos =
            rentInfoRepository.getByCheckOutBetweenDates(startDate, endDate);

        System.out.println("=== CheckOut болгон RentInfo ===");
        for (RentInfo rent : rentInfos){


        System.out.println("ID: " + rent.getId());
        System.out.println("CheckOut Date: " + rent.getCheckOutDate());
        System.out.println("----------------------");

        //  2. Белгилүү agency боюнча учурда ижарада турган үйлөрдүн саны
        Long agencyId = 1L;

        Long rentedCount =
                rentInfoRepository.countCurrentRentedHouses(agencyId);

        System.out.println("=== Азыр ижарада турган үйлөрдүн саны ===");
        System.out.println("Agency ID: " + agencyId);
        System.out.println("Count: " + rentedCount);


    }

}
