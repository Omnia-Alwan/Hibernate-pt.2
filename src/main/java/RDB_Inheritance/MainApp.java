package RDB_Inheritance;

import ComplexMapping.CompositeIDs.Address;
import ComplexMapping.CompositeIDs.Name;
import ComplexMapping.CompositeIDs.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class MainApp {
    public static void main(String[] args) {

        EntityManagerFactory factory= Persistence.createEntityManagerFactory("hibernate-demo");
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();



        em.getTransaction().commit();

        factory.close();

    }
}
