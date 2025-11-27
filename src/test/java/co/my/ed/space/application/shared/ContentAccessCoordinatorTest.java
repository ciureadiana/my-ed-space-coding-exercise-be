package co.my.ed.space.application.shared;

import co.my.ed.space.application.query.access.AccessDenialReason;
import co.my.ed.space.domain.model.course.Course;
import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import co.my.ed.space.domain.model.student.StudentId;
import co.my.ed.space.domain.service.ContentAccessPolicy;
import co.my.ed.space.testsupport.fakes.FakeCourseRepository;
import co.my.ed.space.testsupport.fakes.FakeEnrolmentRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ContentAccessCoordinatorTest {
    @Test
    void shouldFailIfStudentIsNotEnrolledInCourse() {
        FakeEnrolmentRepository enrolmentRepository = new FakeEnrolmentRepository();
        FakeCourseRepository courseRepo = new FakeCourseRepository();
        ContentAccessPolicy policy = new ContentAccessPolicy();
        ContentAccessCoordinator coordinator = new ContentAccessCoordinator(enrolmentRepository, courseRepo, policy);


        ContentAccessCoordinator.Result result =  coordinator.loadEnrolmentAndCourse(
                LocalDateTime.now(),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID())
        );

        assertFalse(result.allowed());
        assertEquals(AccessDenialReason.NOT_ENROLLED, result.reason());
    }

    @Test
    void shouldFailIfEnrolmentIsExpired() {
        FakeEnrolmentRepository enrolmentRepository = new FakeEnrolmentRepository();
        FakeCourseRepository courseRepo = new FakeCourseRepository();
        ContentAccessPolicy policy = new ContentAccessPolicy();
        ContentAccessCoordinator coordinator = new ContentAccessCoordinator(enrolmentRepository, courseRepo, policy);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());

        Enrolment enrolment = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                studentId,
                courseId,
                LocalDateTime.now().minusDays(7),
                LocalDateTime.now().minusDays(1)
        );

        enrolmentRepository.save(enrolment);

        ContentAccessCoordinator.Result result =  coordinator.loadEnrolmentAndCourse(
                LocalDateTime.now(),
                studentId,
                courseId
        );

        assertFalse(result.allowed());
        assertEquals(AccessDenialReason.NOT_ENROLLED, result.reason());
    }

    @Test
    void shouldFailIfCourseIsNotStartedYet() {
        FakeEnrolmentRepository enrolmentRepository = new FakeEnrolmentRepository();
        FakeCourseRepository courseRepo = new FakeCourseRepository();
        ContentAccessPolicy policy = new ContentAccessPolicy();
        ContentAccessCoordinator coordinator = new ContentAccessCoordinator(enrolmentRepository, courseRepo, policy);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());

        Course course =  new Course(
                courseId,
                "Test Course",
                "A Test Course description",
                LocalDateTime.now().plusDays(2),
                LocalDateTime.now().plusDays(5),
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        courseRepo.save(course);

        Enrolment enrolment = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                studentId,
                courseId,
                LocalDateTime.now().minusDays(7),
                LocalDateTime.now().plusDays(7)
        );

        enrolmentRepository.save(enrolment);

        ContentAccessCoordinator.Result result =  coordinator.loadEnrolmentAndCourse(
                LocalDateTime.now(),
                studentId,
                courseId
        );

        assertFalse(result.allowed());
        assertEquals(AccessDenialReason.COURSE_NOT_STARTED, result.reason());
    }
}
