package N_1Problem;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import javax.persistence.*;
import java.util.*;

@NoArgsConstructor
@Data
@ToString
//@Entity
//@BatchSize(size = 6)
public class Customer {
    @Id
    @GeneratedValue
    private Long id;
    private String firstName;
    private String lastName;

    @OneToOne(cascade = CascadeType.ALL)
    private Address address;

    @ManyToOne(cascade = CascadeType.ALL)
    private SalesRep salesRep;

    //    @OneToMany(cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
    @OneToMany(cascade = CascadeType.PERSIST)
    @JoinColumn
    @LazyCollection(LazyCollectionOption.EXTRA)
    private List<Book> books = new ArrayList<>();

    public Customer(String firstName,String lastName) {
        this.lastName=lastName;
        this.firstName = firstName;
    }
    public void addBook(Book b){
        books.add(b);
    }


}
