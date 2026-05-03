package Queries;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
@Data
@ToString
@NoArgsConstructor
//@Entity
public class PhoneNumber {

    @Id
    @GeneratedValue
    private Long id;

    private String number;
    private String type;

    public PhoneNumber(String number, String type) {
        this.number = number;
        this.type = type;
    }
}
