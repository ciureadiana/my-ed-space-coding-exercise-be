package co.my.ed.space.domain.model.student;

import co.my.ed.space.domain.model.shared.DomainId;

import java.util.UUID;

public class StudentId extends DomainId {
    public StudentId(UUID value) {
        super(value);
    }
}
