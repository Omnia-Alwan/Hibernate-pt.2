package RDB_Inheritance.TablePerConcrete;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@NoArgsConstructor
@Setter
@Getter
//@Entity
//@MappedSuperclass
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;

    private double balance;

    public Account(double balance) {
        this.balance = balance;
    }
}
