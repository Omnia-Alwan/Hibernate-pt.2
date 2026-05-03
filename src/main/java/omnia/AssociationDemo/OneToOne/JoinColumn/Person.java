package omnia.AssociationDemo.OneToOne.JoinColumn;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Setter
@Getter
//@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long person_id;

    private String fname;
    private String lname;

    @OneToOne(mappedBy = "person", cascade = CascadeType.PERSIST)
    @JoinColumn(name = "address_id")
    private Address address;

    public Person(String fname, String lname) {
        this.fname = fname;
        this.lname = lname;
    }
}
