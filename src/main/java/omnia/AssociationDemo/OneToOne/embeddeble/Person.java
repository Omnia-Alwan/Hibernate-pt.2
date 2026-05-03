package omnia.AssociationDemo.OneToOne.embeddeble;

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

    @Embedded
    private Address address;
}
