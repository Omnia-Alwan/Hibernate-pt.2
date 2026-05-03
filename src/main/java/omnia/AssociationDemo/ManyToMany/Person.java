package omnia.AssociationDemo.ManyToMany;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Setter
@Getter
//@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long person_id;

    private String fname;
    private String lname;

    @ManyToMany
    private List<Car> cars;


}
