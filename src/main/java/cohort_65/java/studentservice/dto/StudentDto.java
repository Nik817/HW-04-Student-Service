package cohort_65.java.studentservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    Integer id;
    String name;
    String updateName;

    public StudentDto(int id, String name, UpdateStudentDto updateStudent) {
    }
}
