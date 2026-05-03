package RDB_Inheritance.TablePerConcrete;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;

@NoArgsConstructor
@Setter
@Getter
//@Entity
public class Checking extends Account {
    @Column(name = "[limit]")
    private double limit;

    public Checking(double balance, double limit) {
        super(balance);
        this.limit = limit;
    }
}
