package Queries;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@ToString(exclude = {"address"})
@NoArgsConstructor
@Data
//@Entity
//@NamedQueries({
//        @NamedQuery(name="Person.selectAll", query = "select p from Person p")
//})
public class Person {
    @Id
    @GeneratedValue
    private Long Id;

    private String fname;
    private String lname;
    @ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private Address address;

    @OneToMany(cascade = CascadeType.ALL)
    @LazyCollection(LazyCollectionOption.EXTRA)
    @JoinColumn(name = "person_id")
    private List<PhoneNumber> phoneNumbers=new ArrayList<>();

    public Person(String fname, String lname) {
        this.fname = fname;
        this.lname = lname;
    }

    public void addPhoneNumber(PhoneNumber phoneNumber){
        phoneNumbers.add(phoneNumber);
    }
}
