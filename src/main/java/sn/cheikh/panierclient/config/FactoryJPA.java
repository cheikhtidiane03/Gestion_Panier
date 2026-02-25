package sn.cheikh.panierclient.config;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FactoryJPA {

    private static EntityManagerFactory emf;
    private FactoryJPA(){

    }

    public static EntityManagerFactory getEmf(){
        if (emf==null) emf = Persistence.createEntityManagerFactory("panier");
        return emf;
    }

    public static EntityManager getManager(){
        return getEmf().createEntityManager();
    }

    public static void close() {
    }
}
