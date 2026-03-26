package org.example.config;

import jakarta.persistence.EntityManager;
import org.example.entity.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateConfig {
    public static EntityManager getEntityManager(){

    Properties properties=new Properties();

    properties.put(Environment.JAKARTA_JDBC_DRIVER,"org.postgresql.Driver");
    properties.put(Environment.JAKARTA_JDBC_URL,"jdbc:postgresql://localhost:5433/postgres");
    properties.put(Environment.JAKARTA_JDBC_USER,"postgres");
    properties.put(Environment.JAKARTA_JDBC_PASSWORD,"1234");
    properties.put(Environment.HBM2DDL_AUTO,"update");
    properties.put(Environment.DIALECT,"org.hibernate.dialect.PostgreSQLDialect");
    properties.put(Environment.SHOW_SQL,true);

    Configuration configuration=new Configuration();
        configuration.addProperties(properties);
        configuration.addAnnotatedClass(RentInfo.class);
        configuration.addAnnotatedClass(Owner.class);
        configuration.addAnnotatedClass(House.class);
        configuration.addAnnotatedClass(Customer.class);
        configuration.addAnnotatedClass(Agency.class);
        configuration.addAnnotatedClass(Address.class);


        return configuration.buildSessionFactory().createEntityManager();
}
}
