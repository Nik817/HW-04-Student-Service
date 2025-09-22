package cohort_65.java.studentservice.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Integer id;
    @Setter
    private String firstName;
    private String lastName;

    public Student(Integer id, String firstName) {
    }

    public void setLastName(String lastName) {
    }
}
