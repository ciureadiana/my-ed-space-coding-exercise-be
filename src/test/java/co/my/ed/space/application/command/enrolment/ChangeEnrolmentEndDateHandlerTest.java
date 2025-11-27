package co.my.ed.space.application.command.enrolment;

import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import co.my.ed.space.domain.model.student.StudentId;
import co.my.ed.space.testsupport.fakes.FakeEnrolmentRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ChangeEnrolmentEndDateHandlerTest {
    @Test
    void shouldUpdateEnrolmentWithNewEndDate() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(1)
        );

        repo.save(existing);

        ChangeEnrolmentEndDateHandler handler = new ChangeEnrolmentEndDateHandler(repo);

        ChangeEnrolmentEndDateCommand command = new ChangeEnrolmentEndDateCommand(
                existing.getId(),
                LocalDateTime.now().plusDays(5)
        );

        handler.handle(command);

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldNotUpdateEnrolmentWhenItDoesNotExist() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        ChangeEnrolmentEndDateHandler handler = new ChangeEnrolmentEndDateHandler(repo);

        ChangeEnrolmentEndDateCommand command = new ChangeEnrolmentEndDateCommand(
                new EnrolmentId(UUID.randomUUID()),
                LocalDateTime.now().plusDays(5)
        );

        assertThrows(IllegalStateException.class, () -> handler.handle(command));

        assertEquals(0, repo.saveCount());
    }

    @Test
    void shouldNotUpdateEnrolmentWhenNewEndDateIsBeforeEnrolledAt() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(1)
        );

        repo.save(existing);

        ChangeEnrolmentEndDateHandler handler = new ChangeEnrolmentEndDateHandler(repo);

        ChangeEnrolmentEndDateCommand command = new ChangeEnrolmentEndDateCommand(
                existing.getId(),
                LocalDateTime.now().minusDays(5)
        );

        assertThrows(IllegalStateException.class, () -> handler.handle(command));

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldNotUpdateEnrolmentWhenNewEndDateIsEqualWithEnrolledAt() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        LocalDateTime enrolledAt = LocalDateTime.now();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                enrolledAt,
                LocalDateTime.now().plusDays(1)
        );

        repo.save(existing);

        ChangeEnrolmentEndDateHandler handler = new ChangeEnrolmentEndDateHandler(repo);

        ChangeEnrolmentEndDateCommand command = new ChangeEnrolmentEndDateCommand(
                existing.getId(),
                enrolledAt
        );

        assertThrows(IllegalStateException.class, () -> handler.handle(command));

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldUpdateEnrolmentWithOlderNewEndDate() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(6)
        );

        repo.save(existing);

        ChangeEnrolmentEndDateHandler handler = new ChangeEnrolmentEndDateHandler(repo);

        ChangeEnrolmentEndDateCommand command = new ChangeEnrolmentEndDateCommand(
                existing.getId(),
                LocalDateTime.now().plusDays(3)
        );

        handler.handle(command);

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldUpdateEnrolmentWithExtendedNewEndDate() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(6)
        );

        repo.save(existing);

        ChangeEnrolmentEndDateHandler handler = new ChangeEnrolmentEndDateHandler(repo);

        ChangeEnrolmentEndDateCommand command = new ChangeEnrolmentEndDateCommand(
                existing.getId(),
                LocalDateTime.now().plusDays(20)
        );

        handler.handle(command);

        assertEquals(1, repo.saveCount());
    }

    @Test
    void shouldUpdateEnrolmentWithNullNewEndDate() {
        FakeEnrolmentRepository repo = new FakeEnrolmentRepository();

        Enrolment existing = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                new StudentId(UUID.randomUUID()),
                new CourseId(UUID.randomUUID()),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(6)
        );

        repo.save(existing);

        ChangeEnrolmentEndDateHandler handler = new ChangeEnrolmentEndDateHandler(repo);

        ChangeEnrolmentEndDateCommand command = new ChangeEnrolmentEndDateCommand(
                existing.getId(),
                null
        );

        handler.handle(command);

        assertEquals(1, repo.saveCount());
    }
}
