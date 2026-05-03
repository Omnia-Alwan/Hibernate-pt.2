package Queries;

import javax.persistence.*;
import java.util.List;

public class mainApp {
    final static EntityManagerFactory factory= Persistence.createEntityManagerFactory("hibernate-demo");

    private static void createQuery(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();


        //it returns an object ,and you'll have to downcast
//        Query query= em.createQuery("from Person");

        //JPQL use entity's name and fields' names
        TypedQuery<Person> query=em.createQuery("select p from Person p where p.fname = :name", Person.class);
        query.setParameter("name","omnia");
        List<Person> people= query.getResultList();
        System.out.println(people);
        em.getTransaction().commit();
        em.close();
    }
    private static void singleResult(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

        TypedQuery<Person> query=em.createQuery("select p from Person p where p.fname = :name", Person.class);
        query.setParameter("name","omnia");
        Person people= query.getSingleResult();
        List<Person> personList= query.getResultList();
        System.out.println(people);
        System.out.println(personList);
        em.getTransaction().commit();
        em.close();
    }
    private static void namedQuery(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

        TypedQuery<Person> query= em.createNamedQuery("Person.selectAll", Person.class);
        List<Person> people= query.getResultList();
        System.out.println(people);

        em.getTransaction().commit();
        em.close();
    }
    private static void polymorphicQuery(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

        Account checking= new Checking(3000,300);
        Account savings= new Savings(4000,400);
        em.persist(checking);
        em.persist(savings);

        TypedQuery<Account> query= em.createQuery("from Account",Account.class);

        List<Account> accounts= query.getResultList();
        System.out.println(accounts);
        em.getTransaction().commit();
        em.close();
    }
    private static void parameterizedQuery(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();
        String firstName="Emma", lastName="Johnson";
//        TypedQuery<Person> query= em.createQuery("select p from Person p where p.fname= :name and p.lname= :namee",Person.class);
//
//        query.setParameter("name",firstName);
//        query.setParameter("namee",lastName);

        TypedQuery<Person> query= em.createQuery("select p from Person p where p.fname= ?5 and p.lname= ?6",Person.class);
        query.setParameter(5,firstName);
        query.setParameter(6,lastName);
        List<Person> people= query.getResultList();
        System.out.println(people);
        em.getTransaction().commit();
        em.close();
    }
    private static void pagination(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

//        TypedQuery<Person> query= em.createQuery("from Person", Person.class);

        //using order by
       /* TypedQuery<Person> query= em.createQuery("select p from Person p order by p.fname DESC", Person.class);
        //0-based
        query.setFirstResult(0);
        query.setMaxResults(3);
*/
        TypedQuery<Person> query= em.createQuery("select p from Person p where p.lname ='Doe'", Person.class);

        List<Person> people= query.getResultList();
        System.out.println(people);
        em.getTransaction().commit();
        em.close();
    }
    private static void JoinCollection(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

       /* Person p1= new Person("Gumball","Waterson");
        p1.addPhoneNumber(new PhoneNumber("01201654713","mobile"));
        p1.addPhoneNumber(new PhoneNumber("0482227843","home"));
        Person p2= new Person("Darwin","Waterson");
        p2.addPhoneNumber(new PhoneNumber("010846322","mobile"));
        p2.addPhoneNumber(new PhoneNumber("0482227843","home"));

        em.persist(p1);
        em.persist(p2);*/

//1.return a list of object from a join collection
        TypedQuery<Object[]> query1= em.createQuery("from Person p join p.phoneNumbers n where n.number like '0%'",Object[].class);
        List<Object[]> list1= query1.getResultList();
        for(Object[] obj:list1){
            System.out.println(obj[0]);
            System.out.println(obj[1]);
        }
//2. using select clause to return a list of one object
        /*TypedQuery<Person> query2= em.createQuery("select p from Person p join p.phoneNumbers n where n.number like '0%'",Person.class);
        List<Person>people= query2.getResultList();
        System.out.println(people);*/

//3.using DISTINCT keyword
        /*TypedQuery<Person> query3 = em.createQuery("SELECT distinct p\n" +
                "FROM Person p\n" +
                "JOIN p.phoneNumbers n\n" +
                "WHERE n.number LIKE '0%'",Person.class);
        List<Person>people2= query3.getResultList();
        System.out.println(people2);*/
        em.getTransaction().commit();
        em.close();
    }
    private static void JoinFetch(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

        TypedQuery<Person> query3 = em.createQuery(" FROM Person p\n" +
                "JOIN FETCH p.phoneNumbers n\n" +
                "WHERE n.number LIKE '0%'",Person.class);
        List<Person>people2= query3.getResultList();
        people2.stream().forEach(p->{
            System.out.println("1.................");
            System.out.println(p.getPhoneNumbers());
            System.out.println("2.................");
        });
        em.getTransaction().commit();
        em.close();
    }
    private static void eagerVsLazy(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();


        System.out.println("1..............................");
        TypedQuery<Person> query= em.createQuery("from Person",Person.class);
        System.out.println("2..............................");
        List<Person> people= query.getResultList();
        System.out.println("3..............................");
        for(Person p:people){
            System.out.println("4..............................");
            System.out.println(p.getPhoneNumbers().size());
            System.out.println("5..............................");
        }
        em.getTransaction().commit();
        em.close();
    }
    public static void main(String[] args) {

        //createQuery();
        //namedQuery();
//        polymorphicQuery();
     //   pagination();
        //parameterizedQuery();
//        singleResult();
//        JoinCollection();
//        JoinFetch();
        eagerVsLazy();
        factory.close();

    }
}
