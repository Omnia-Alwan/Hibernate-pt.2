package Queries;

import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@NoArgsConstructor
@ToString
//@Entity
public class Account {

    @Id
    @GeneratedValue
    private Long Id;

    private double balance;

    public Account(double balance) {
        this.balance = balance;
    }
}
