package co.my.ed.space.testsupport.fakes;

import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import co.my.ed.space.domain.model.student.StudentId;
import co.my.ed.space.domain.port.out.EnrolmentRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FakeEnrolmentRepository implements EnrolmentRepository {

    private final List<Enrolment> stored = new ArrayList<>();

    @Override
    public Optional<Enrolment> findActiveByStudentAndCourse(StudentId studentId, CourseId courseId) {
        LocalDateTime now = LocalDateTime.now();

        return stored.stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .filter(e -> e.getCourseId().equals(courseId))
                .filter(e -> e.isActive(now))
                .findFirst();
    }

    @Override
    public List<Enrolment> findAllByStudentAndCourse(StudentId studentId, CourseId courseId) {
        return List.of();
    }

    @Override
    public List<Enrolment> findByStudent(StudentId studentId) {
        return List.of();
    }

    @Override
    public List<Enrolment> findByCourseId(CourseId courseId) {
        return List.of();
    }

    @Override
    public void save(Enrolment enrolment) {
        stored.add(enrolment);
    }

    @Override
    public void update(Enrolment enrolment) {
        findById(enrolment.getId())
                .ifPresent(existing -> {
                    stored.remove(existing);
                    stored.add(enrolment);
                });
    }

    @Override
    public Optional<Enrolment> findById(EnrolmentId id) {
        return stored.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    public int saveCount() {
        return stored.size();
    }
}
