package omnia.AssociationDemo.ManyToOne;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Setter
@Getter
//@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID;
    private String name;

    /*@OneToMany
    @JoinColumn (name="p_id")
    private List<Orders> ordersList;*/
}
