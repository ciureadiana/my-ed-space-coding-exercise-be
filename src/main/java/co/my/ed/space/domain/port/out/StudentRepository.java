package co.my.ed.space.domain.port.out;

import co.my.ed.space.domain.model.student.Student;
import co.my.ed.space.domain.model.student.StudentId;

import java.util.Optional;

public interface StudentRepository {
    void save(Student student);
    Optional<Student> findById(StudentId id);
}
