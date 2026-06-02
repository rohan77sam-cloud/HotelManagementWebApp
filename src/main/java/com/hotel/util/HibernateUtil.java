package com.hotel.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {

        sessionFactory =
                new Configuration()
                        .configure()
                        .addAnnotatedClass(com.hotel.entity.UserEntity.class)
                        .addAnnotatedClass(com.hotel.entity.RoomEntity.class)
                        .addAnnotatedClass(com.hotel.entity.FoodEntity.class)
                        .addAnnotatedClass(com.hotel.entity.PaymentEntity.class)
                        .buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}