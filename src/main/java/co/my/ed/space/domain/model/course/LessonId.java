package co.my.ed.space.domain.model.course;

import co.my.ed.space.domain.model.shared.DomainId;

import java.util.UUID;

public class LessonId extends DomainId {
    public LessonId(UUID value) {
        super(value);
    }
}
