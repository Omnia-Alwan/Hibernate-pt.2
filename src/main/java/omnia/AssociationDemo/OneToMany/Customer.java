package omnia.AssociationDemo.OneToMany;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Setter
@Getter
//@Entity
public class Customer {

    //@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long CustomerID;
    private String name;

   // @OneToMany(mappedBy = "customer")
    /*@JoinTable(
            name = "customer_orders",
            joinColumns = @JoinColumn(name = "customer_id"),
            inverseJoinColumns = @JoinColumn(name = "order_id")
    )*///1st column is customer's id, 2nd column is order id
    //@JoinColumn
    private List<Orders> ordersList;
}
