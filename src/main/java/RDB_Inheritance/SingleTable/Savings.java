package RDB_Inheritance.SingleTable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@NoArgsConstructor
@Setter
@Getter
//@Entity
@DiscriminatorValue("02")
public class Savings extends Account{

    private double interest;

    public Savings(double balance, double interest) {
        super(balance);
        this.interest = interest;
    }
}
