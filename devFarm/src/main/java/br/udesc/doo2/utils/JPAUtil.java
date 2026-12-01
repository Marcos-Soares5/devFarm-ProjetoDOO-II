package br.udesc.doo2.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static EntityManagerFactory emf;

    static {
        System.setProperty("net.bytebuddy.experimental", "true");
        emf = Persistence.createEntityManagerFactory("devfarm");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }));
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
