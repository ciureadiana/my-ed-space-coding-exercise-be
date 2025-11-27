package co.my.ed.space.application.query;

import co.my.ed.space.application.dto.AccessResult;
import co.my.ed.space.application.query.access.AccessDenialReason;
import co.my.ed.space.application.query.access.CanStudentAccessLessonHandler;
import co.my.ed.space.application.query.access.CanStudentAccessLessonQuery;
import co.my.ed.space.application.shared.ContentAccessCoordinator;
import co.my.ed.space.domain.model.course.Course;
import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.course.Lesson;
import co.my.ed.space.domain.model.course.LessonId;
import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import co.my.ed.space.domain.model.student.StudentId;
import co.my.ed.space.domain.service.ContentAccessPolicy;
import co.my.ed.space.testsupport.fakes.FakeCourseRepository;
import co.my.ed.space.testsupport.fakes.FakeEnrolmentRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CanStudentAccessLessonHandlerTest {
    @Test
    void shouldFailIfLessonScheduledInFuture() {
        FakeEnrolmentRepository enrolmentRepository = new FakeEnrolmentRepository();
        FakeCourseRepository courseRepo = new FakeCourseRepository();
        ContentAccessPolicy policy = new ContentAccessPolicy();
        ContentAccessCoordinator coordinator = new ContentAccessCoordinator(enrolmentRepository, courseRepo, policy);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        LessonId lessonId = new LessonId(UUID.randomUUID());

        List<Lesson> lessons = new ArrayList<>();
        Lesson lesson = new Lesson(lessonId, "Lesson 1", "Description of Lesson 1", LocalDateTime.now().plusDays(3));
        lessons.add(lesson);

        Course course =  new Course(
                courseId,
                "Test Course",
                "A Test Course description",
                LocalDateTime.now(),
                LocalDateTime.now().plusDays(5),
                lessons,
                new ArrayList<>(),
                new ArrayList<>()
        );

        courseRepo.save(course);

        Enrolment enrolment = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                studentId,
                courseId,
                LocalDateTime.now().minusDays(7),
                LocalDateTime.now().plusDays(10)
        );

        enrolmentRepository.save(enrolment);

        CanStudentAccessLessonHandler handler = new CanStudentAccessLessonHandler(policy, coordinator);

        CanStudentAccessLessonQuery query = new CanStudentAccessLessonQuery(
                studentId,
                courseId,
                lessonId,
                LocalDateTime.now()
        );

        AccessResult result = handler.handle(query);

        assertFalse(result.allowed());
        assertEquals(AccessDenialReason.LESSON_NOT_AVAILABLE_YET, result.reason());
    }

    @Test
    void shouldSucceedIfEnrolledActiveCourseStartedAndLessonStarted() {
        FakeEnrolmentRepository enrolmentRepository = new FakeEnrolmentRepository();
        FakeCourseRepository courseRepo = new FakeCourseRepository();
        ContentAccessPolicy policy = new ContentAccessPolicy();
        ContentAccessCoordinator coordinator = new ContentAccessCoordinator(enrolmentRepository, courseRepo, policy);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        LessonId lessonId = new LessonId(UUID.randomUUID());

        List<Lesson> lessons = new ArrayList<>();
        Lesson lesson = new Lesson(lessonId, "Lesson 1", "Description of Lesson 1", LocalDateTime.now().minusMinutes(1));
        lessons.add(lesson);

        Course course =  new Course(
                courseId,
                "Test Course",
                "A Test Course description",
                LocalDateTime.now().minusDays(6),
                LocalDateTime.now().plusDays(3),
                lessons,
                new ArrayList<>(),
                new ArrayList<>()
        );

        courseRepo.save(course);

        Enrolment enrolment = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                studentId,
                courseId,
                LocalDateTime.now().minusDays(7),
                LocalDateTime.now().plusDays(10)
        );

        enrolmentRepository.save(enrolment);

        CanStudentAccessLessonHandler handler = new CanStudentAccessLessonHandler(policy, coordinator);

        CanStudentAccessLessonQuery query = new CanStudentAccessLessonQuery(
                studentId,
                courseId,
                lessonId,
                LocalDateTime.now()
        );

        AccessResult result = handler.handle(query);

        assertTrue(result.allowed());
        assertNull(result.reason());
    }

    @Test
    void shouldFailIfLessonIdIsNotFoundInCourse() {
        FakeEnrolmentRepository enrolmentRepository = new FakeEnrolmentRepository();
        FakeCourseRepository courseRepo = new FakeCourseRepository();
        ContentAccessPolicy policy = new ContentAccessPolicy();
        ContentAccessCoordinator coordinator = new ContentAccessCoordinator(enrolmentRepository, courseRepo, policy);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        LessonId lessonId = new LessonId(UUID.randomUUID());

        Course course =  new Course(
                courseId,
                "Test Course",
                "A Test Course description",
                LocalDateTime.now(),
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
                LocalDateTime.now().plusDays(10)
        );

        enrolmentRepository.save(enrolment);

        CanStudentAccessLessonHandler handler = new CanStudentAccessLessonHandler(policy, coordinator);

        CanStudentAccessLessonQuery query = new CanStudentAccessLessonQuery(
                studentId,
                courseId,
                lessonId,
                LocalDateTime.now()
        );

        AccessResult result = handler.handle(query);

        assertFalse(result.allowed());
        assertEquals(AccessDenialReason.LESSON_NOT_FOUND, result.reason());
    }
}
