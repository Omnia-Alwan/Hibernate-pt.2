package omnia.AssociationDemo.OneToOne.sharedPK;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Setter
@Getter
@Entity
public class Address {
    @Id
    private Long addr_id;


    private String street;
    private String zipCode;

    @OneToOne
    @PrimaryKeyJoinColumn
    private Person person;

    public Address(String street, String zipCode) {
        this.street = street;
        this.zipCode = zipCode;
    }
}
