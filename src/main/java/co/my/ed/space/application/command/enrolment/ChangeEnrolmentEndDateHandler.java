package co.my.ed.space.application.command.enrolment;


import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.port.out.EnrolmentRepository;

public class ChangeEnrolmentEndDateHandler {

    private final EnrolmentRepository enrolmentRepository;

    public ChangeEnrolmentEndDateHandler(EnrolmentRepository enrolmentRepository) {
        this.enrolmentRepository = enrolmentRepository;
    }

    public void handle(ChangeEnrolmentEndDateCommand command) {
        var existingEnrolment = enrolmentRepository.findById(command.enrolmentId());

        if(existingEnrolment.isEmpty()) {
            throw new IllegalStateException("Enrolment not found");
        }

        Enrolment enrolment = new Enrolment(
                existingEnrolment.get().getId(),
                existingEnrolment.get().getStudentId(),
                existingEnrolment.get().getCourseId(),
                existingEnrolment.get().getEnrolledAt(),
                command.newEndDateTime()
        );

        enrolmentRepository.update(enrolment);
    }
}
