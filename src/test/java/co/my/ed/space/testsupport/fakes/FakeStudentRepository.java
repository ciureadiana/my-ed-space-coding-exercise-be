package co.my.ed.space.testsupport.fakes;

import co.my.ed.space.domain.model.student.Student;
import co.my.ed.space.domain.model.student.StudentId;
import co.my.ed.space.domain.port.out.StudentRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FakeStudentRepository implements StudentRepository {
    private final List<Student> stored = new ArrayList<>();

    @Override
    public void save(Student student) {
        stored.add(student);
    }

    @Override
    public Optional<Student> findById(StudentId id) {
        return stored.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }
}
