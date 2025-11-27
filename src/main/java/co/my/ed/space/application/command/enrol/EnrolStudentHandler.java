package co.my.ed.space.application.command.enrol;

import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import co.my.ed.space.domain.port.out.EnrolmentRepository;

import java.util.UUID;

public class EnrolStudentHandler {

    private final EnrolmentRepository enrolmentRepository;

    public EnrolStudentHandler(EnrolmentRepository enrolmentRepository) {
        this.enrolmentRepository = enrolmentRepository;
    }

    public void handle(EnrolStudentCommand command) {
        var existingEnrolment = enrolmentRepository.findActiveByStudentAndCourse(command.studentId(), command.courseId());

        if (existingEnrolment.isPresent()) {
            throw new IllegalStateException("Student already enrolled in this course");
        }

        Enrolment enrolment = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                command.studentId(),
                command.courseId(),
                command.enrolledAt(),
                command.endDateTime()
        );

        enrolmentRepository.save(enrolment);
    }
}