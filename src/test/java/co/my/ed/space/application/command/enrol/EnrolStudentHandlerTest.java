package co.my.ed.space.application.command.enrol;

import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import co.my.ed.space.domain.model.student.StudentId;
import co.my.ed.space.testsupport.fakes.FakeEnrolmentRepository;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class EnrolStudentHandlerTest {
    @Test
    void shouldCreateNewEnrolmentWhenNoneExists() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        EnrolStudentHandler handler = new EnrolStudentHandler(repo);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        LocalDateTime enrolledAt = LocalDateTime.now();
        LocalDateTime endDateTime = LocalDateTime.now().plusDays(1);

        EnrolStudentCommand command = new EnrolStudentCommand(
                studentId,
                courseId,
                enrolledAt,
                endDateTime
        );

        handler.handle(command);

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldCreateNewEnrolmentWhenEndDateTimeIsNull() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        EnrolStudentHandler handler = new EnrolStudentHandler(repo);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        LocalDateTime enrolledAt = LocalDateTime.now();

        EnrolStudentCommand command = new EnrolStudentCommand(
                studentId,
                courseId,
                enrolledAt,
                null
        );

        handler.handle(command);

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldNotCreateNewEnrolmentWhenActiveEnrolmentExists() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(1)
        );

        repo.save(existing);

        EnrolStudentHandler handler = new EnrolStudentHandler(repo);

        EnrolStudentCommand command = new EnrolStudentCommand(
                existing.getStudentId(),
                existing.getCourseId(),
                LocalDateTime.now(),
                null
        );

        assertThrows(IllegalStateException.class, () -> handler.handle(command));

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldCreateNewEnrolmentWhenPreviousIsCompleted() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                LocalDateTime.now().minusDays(7),
                LocalDateTime.now()
        );

        repo.save(existing);

        EnrolStudentHandler handler = new EnrolStudentHandler(repo);

        EnrolStudentCommand command = new EnrolStudentCommand(
                existing.getStudentId(),
                existing.getCourseId(),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(5)
        );

        handler.handle(command);

        assertEquals(2, repo.saveCount());
    }

    @Test
    void shouldNotCreateNewEnrolmentWhenEnrolledAtIsAfterEndDateTime() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();
        EnrolStudentHandler handler = new EnrolStudentHandler(repo);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        LocalDateTime enrolledAt = LocalDateTime.now();
        LocalDateTime endDateTime = LocalDateTime.now().minusDays(1);

        EnrolStudentCommand command = new EnrolStudentCommand(
                studentId,
                courseId,
                enrolledAt,
                endDateTime
        );

        assertThrows(IllegalStateException.class, () -> handler.handle(command));

        assertEquals(0, repo.saveCount());
    }

    @Test
    void shouldCreateNewEnrolmentWhenEnrolledAtIsInTheFuture() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();
        EnrolStudentHandler handler = new EnrolStudentHandler(repo);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        LocalDateTime enrolledAt = LocalDateTime.now().plusDays(3);
        LocalDateTime endDateTime = LocalDateTime.now().plusDays(9);

        EnrolStudentCommand command = new EnrolStudentCommand(
                studentId,
                courseId,
                enrolledAt,
                endDateTime
        );

        handler.handle(command);

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldCreateNewEnrolmentWhenEnrolledAtIsInThePast() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();
        EnrolStudentHandler handler = new EnrolStudentHandler(repo);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        LocalDateTime enrolledAt = LocalDateTime.now().minusDays(9);
        LocalDateTime endDateTime = LocalDateTime.now().minusDays(3);

        EnrolStudentCommand command = new EnrolStudentCommand(
                studentId,
                courseId,
                enrolledAt,
                endDateTime
        );

        handler.handle(command);

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldNotCreateUpdateOldEnrolmentWhenNewOneIsCreated() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(1)
        );

        repo.save(existing);

        EnrolStudentHandler handler = new EnrolStudentHandler(repo);

        LocalDateTime enrolledAt = LocalDateTime.now().minusDays(3);
        LocalDateTime endDateTime = LocalDateTime.now().minusDays(9);

        EnrolStudentCommand command = new EnrolStudentCommand(
                existing.getStudentId(),
                existing.getCourseId(),
                enrolledAt,
                endDateTime
        );

        assertThrows(IllegalStateException.class, () -> handler.handle(command));

        assertEquals(1, repo.saveCount());
    }
}