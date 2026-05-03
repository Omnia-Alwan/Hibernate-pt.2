package omnia.AssociationDemo.OneToMany;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinTable;
import javax.persistence.ManyToOne;

@Setter
@Getter
//@Entity
public class Orders {

    //@Id
    private Long ID;
    private int dishesNumber;

    /*@ManyToOne
    @JoinTable (name="BidirectionalCustomerOrder")*/
    //@ManyToOne
    //@JoinTable (name = "CustomerOrderBI")
    private Customer customer;

}
