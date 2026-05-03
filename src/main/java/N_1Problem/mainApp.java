package N_1Problem;

import javax.persistence.*;
import java.util.Arrays;
import java.util.List;

public class mainApp {
    final static EntityManagerFactory emf= Persistence.createEntityManagerFactory("hibernate-demo");



    private static void EntityGraphAndJoinFetch(){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        /*Customer cust1 = new Customer("Frank", "Brown");
        Customer cust2 = new Customer("Jane", "Terrien");
        Customer cust3 = new Customer("John", "Doe");

        cust1.setAddress(new Address("Fairfield", "Iowa"));
        cust2.setAddress(new Address("Chicago", "Illinois"));
        cust3.setAddress(new Address("Washington", "Iowa"));

        cust1.addBook(
                new Book("Harry Potter and the Deathly Hallows",
                        new Author("J.K. Rowlings")));
        cust1.addBook(
                new Book("Unseen Academicals (Discworld)",
                        new Author("Terry Pratchett")));
        cust1.addBook(
                new Book("The Color of Magic (Discworld)",
                        new Author("Terry Pratchett")));
        cust2.addBook(
                new Book("Twilight (The Twilight Saga, Book1)",
                        new Author("Stephenie Meyer")));
        em.persist(cust1);
        em.persist(cust2);
        em.persist(cust3);

        em.getTransaction().commit();
        em.close();

        em=emf.createEntityManager();*/
        System.out.println("1........................");
        /*
        TypedQuery<Customer>query= em.createQuery("from Customer", Customer.class);
        //1.Entity Graph
        EntityGraph<Customer>graph= em.createEntityGraph(Customer.class);
        graph.addAttributeNodes("address");
        graph.addSubgraph("books").addAttributeNodes("author");*/

        //it's dynamic; you can turn it off by commenting this line
//        query.setHint("javax.persistence.fetchgraph",graph);

        TypedQuery<Customer>query= em.createQuery("from Customer c join fetch c.address join fetch c.books b join fetch b.author", Customer.class);
        System.out.println("2........................");
        List<Customer> customers= query.getResultList();
        System.out.println("3........................");
        for(Customer customer:customers){
            System.out.println("4........................");
            System.out.println(customer.getAddress().getCity());
            System.out.println("5........................");
            List<Book>books=customer.getBooks();
            System.out.println("6........................");
            for(Book book: books){
                System.out.println();
                System.out.println("7........................");
                System.out.println(book.getAuthor().getName());
                System.out.println("8........................");
                System.out.println();
            }
        }
        System.out.println("9........................");
        em.getTransaction().commit();
        em.close();
    }

    private static void BatchSize(){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        /*SalesRep sr1 = new SalesRep("John Willis");
        SalesRep sr2 = new SalesRep("Mary Long");
        SalesRep sr3 = new SalesRep("John Willis");
        SalesRep sr4 = new SalesRep("Mary Long");

        sr1.addCustomer(new Customer("Frank", "Brown"));
        sr1.addCustomer(new Customer("Jane", "Terrien"));
        sr2.addCustomer(new Customer("John", "Doe"));
        sr2.addCustomer(new Customer("Carol", "Reno"));
        sr3.addCustomer(new Customer("Frank 2", "Brown"));
        sr3.addCustomer(new Customer("Jane 2", "Terrien"));
        sr4.addCustomer(new Customer("John 2", "Doe"));
        sr4.addCustomer(new Customer("Carol 2", "Reno"));

        em.persist(sr1);
        em.persist(sr2);
        em.persist(sr3);
        em.persist(sr4);
        em.getTransaction().commit();
        em.close();
        System.out.println();
        System.out.println();

        em = emf.createEntityManager();
        em.getTransaction().begin();*/

        TypedQuery<SalesRep> query= em.createQuery("from SalesRep", SalesRep.class);
        System.out.println("1.........................");
        List<SalesRep>salesReps= query.getResultList();
        /*EntityGraph<SalesRep>graph= em.createEntityGraph(SalesRep.class);
        graph.addAttributeNodes("customers");

        query.setHint("javax.persistence.fetchgroup",graph);

        */
        System.out.println("2.........................");
        for(SalesRep s: salesReps){
            System.out.println("4.........................");
            System.out.println(s.getCustomers().get(0).getFirstName());
            System.out.println("5.........................");
        }
        System.out.println(salesReps.get(0).getCustomers().get(0).getFirstName());
        System.out.println("6.........................");
        em.getTransaction().commit();
        em.close();
    }
    public static void main(String[] args) {
//        EntityGraphAndJoinFetch();
        BatchSize();
        emf.close();
    }
}
