package ComplexMapping.SecondaryTable;

import javax.persistence.*;
import java.time.LocalDate;

//@Entity
//@SecondaryTable(name="person")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    @Column(table = "person")
    private String firstName;
    @Column(table = "person")
    private String lastName;
    @Column(table = "person")
    private String ssn;
    private String major;
    private LocalDate entryDate;

    public Student(String firstName, String lastName, String ssn, String major, LocalDate entryDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ssn = ssn;
        this.major = major;
        this.entryDate = entryDate;
    }
}
