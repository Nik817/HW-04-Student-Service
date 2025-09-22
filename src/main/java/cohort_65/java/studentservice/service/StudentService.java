package cohort_65.java.studentservice.service;

import cohort_65.java.studentservice.dto.NewStudentDto;
import cohort_65.java.studentservice.dto.StudentDto;

public interface StudentService {

    boolean addStudent(NewStudentDto newStudent);

    StudentDto findStudent(int id);

    StudentDto removeStudent(int id);

    StudentDto updateStudent(int id, String firstName, String lastName);
}