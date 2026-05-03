package omnia.AssociationDemo.ManyToOne;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Setter
@Getter
//@Entity
public class Orders {

    @Id
    private Long ID;
    private int dishesNumber;

    /*@ManyToOne
    @JoinTable(
            name = "personOrder",
            joinColumns = {@JoinColumn(name = "OrderID")},
            inverseJoinColumns = {@JoinColumn(name = "personID")}
    )//1st column is customer's id & 2nd column is order's id
    private Customer customer;*/
}
