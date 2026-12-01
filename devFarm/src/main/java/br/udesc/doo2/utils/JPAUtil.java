package br.udesc.doo2.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * NOVO: classe JPAUtil do slide "Criando EntityManager" do PDF.
 *
 * Mantém uma única EntityManagerFactory (criá-la é caro) e entrega um
 * EntityManager novo a cada operação dos DAOs, que o fecham ao terminar.
 *
 * Nome da unidade de persistência = o definido em META-INF/persistence.xml.
 */
public class JPAUtil {

    private static EntityManagerFactory emf;

    static {
        // Segurança: permite o Hibernate (ByteBuddy) rodar em versões novas do JDK (o pom usa release 26)
        System.setProperty("net.bytebuddy.experimental", "true");
        emf = Persistence.createEntityManagerFactory("devfarm");

        // Fecha a fábrica (e o arquivo do banco) quando a aplicação encerra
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
