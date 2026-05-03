package omnia.AssociationDemo.OneToOne.embeddeble;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Embeddable;
import javax.persistence.Entity;
import javax.persistence.Id;

@Setter
@Getter
@Embeddable
public class Address {

    //no primary key for this class

    private String street;
    private String zipCode;
}
