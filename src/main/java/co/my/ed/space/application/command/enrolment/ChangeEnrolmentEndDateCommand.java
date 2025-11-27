package co.my.ed.space.application.command.enrolment;

import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import java.time.LocalDateTime;

public record ChangeEnrolmentEndDateCommand(
        EnrolmentId enrolmentId,
        LocalDateTime newEndDateTime
) {}