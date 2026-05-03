package ComplexMapping.CompositeIDs;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.CascadeType;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
//@Entity
public class Person {

    @EmbeddedId
    private Name name;

    private int age;

    public Person(Name name, int age) {
        this.name = name;
        this.age = age;
    }

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    private List<Address> addresses= new ArrayList<>();

    public void addAddress(Address address){
        addresses.add(address);
        address.setPerson(this);
    }
}
