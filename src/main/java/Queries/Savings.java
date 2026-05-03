package Queries;

import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.Entity;

@ToString
@NoArgsConstructor
//@Entity
public class Savings extends Account{

    private double interest;


    public Savings(double balance, double interest) {
        super(balance);
        this.interest=interest;
    }
}
