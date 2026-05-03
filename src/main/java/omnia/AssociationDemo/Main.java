package omnia.AssociationDemo;

import omnia.AssociationDemo.ManyToMany.Car;
import omnia.AssociationDemo.OneToOne.sharedPK.Address;
import omnia.AssociationDemo.OneToOne.sharedPK.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        EntityManagerFactory factory= Persistence.createEntityManagerFactory("hibernate-demo");
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();

        Person person= new Person("Omnia","Alwan");
        em.persist(person);

        Address address= new Address("Sekka","2345");
        address.setAddr_id(person.getPerson_id());
        em.persist(address);

        em.getTransaction().commit();

        factory.close();

    }
}