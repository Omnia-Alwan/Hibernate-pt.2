package RDB_Inheritance.TablePerConcrete;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Entity;

@NoArgsConstructor
@Setter
@Getter
//@Entity
public class Savings extends Account {
    private double interest;

    public Savings(double balance, double interest) {
        super(balance);
        this.interest = interest;
    }
}
