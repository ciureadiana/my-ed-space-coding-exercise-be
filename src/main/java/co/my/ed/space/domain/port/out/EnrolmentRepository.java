package co.my.ed.space.domain.port.out;

import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import co.my.ed.space.domain.model.student.StudentId;

import java.util.List;
import java.util.Optional;

public interface EnrolmentRepository {
    void save(Enrolment enrolment);
    void update(Enrolment enrolment);
    Optional<Enrolment> findById(EnrolmentId id);
    Optional<Enrolment> findActiveByStudentAndCourse(StudentId studentId, CourseId courseId);
    List<Enrolment> findAllByStudentAndCourse(StudentId studentId, CourseId courseId);
    List<Enrolment> findByStudent(StudentId studentId);
    List<Enrolment> findByCourseId(CourseId courseId);
}
