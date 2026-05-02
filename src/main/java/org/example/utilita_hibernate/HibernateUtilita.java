package org.example.utilita_hibernate;

import lombok.extern.slf4j.Slf4j;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

@Slf4j
public class HibernateUtilita {

    private static SessionFactory sessionFactory;

    static {
        build();
    }

    private static void build() {
        try {
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");

            String url = System.getProperty("DB_URL");
            String user = System.getProperty("DB_USER");
            String pass = System.getProperty("DB_PASS");

            if (url != null) configuration.setProperty("hibernate.connection.url", url);
            if (user != null) configuration.setProperty("hibernate.connection.username", user);
            if (pass != null) configuration.setProperty("hibernate.connection.password", pass);

            sessionFactory = configuration.buildSessionFactory();

        } catch (Exception e) {
            log.error("Ошибка: ", e);
        }
    }

    public static void rebuild() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
        build();
    }

    public static Session getSession() {
        return sessionFactory.openSession();
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}