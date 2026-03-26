package com.klu.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class StudentUtil {

    private static SessionFactory sf;

    public static SessionFactory getSessionFactory() {

        if (sf == null) {
            sf = new Configuration().configure().buildSessionFactory();
        }

        return sf;
    }
}
