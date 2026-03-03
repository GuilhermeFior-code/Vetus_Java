package br.com.vetus.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {
    private static final EntityManagerFactory FACTORY = Persistence.createEntityManagerFactory("vetus-pu");

    public static EntityManager getEntityManager() {
        return FACTORY.createEntityManager();
    }
}
