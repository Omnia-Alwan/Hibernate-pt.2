package omnia.AssociationDemo.OneToMany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class appMain {
    public static void main(String[] args) {

        EntityManagerFactory factory= Persistence.createEntityManagerFactory("hibernate-demo");
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();

        em.getTransaction().commit();

        factory.close();

    }
}
