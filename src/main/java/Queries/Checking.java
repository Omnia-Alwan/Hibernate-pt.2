package Queries;

import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@ToString
@NoArgsConstructor
//@Entity
public class Checking extends Account{

    @Column(name = "[limit]")
    private double limit;

    public Checking(double balance,double limit) {
        super(balance);
        this.limit = limit;
    }
}
