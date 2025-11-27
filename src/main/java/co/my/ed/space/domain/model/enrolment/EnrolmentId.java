package co.my.ed.space.domain.model.enrolment;

import co.my.ed.space.domain.model.shared.DomainId;

import java.util.UUID;

public class EnrolmentId extends DomainId {
    public EnrolmentId(UUID value) {
        super(value);
    }
}
