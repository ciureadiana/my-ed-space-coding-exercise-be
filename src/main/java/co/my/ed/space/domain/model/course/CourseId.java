package co.my.ed.space.domain.model.course;

import co.my.ed.space.domain.model.shared.DomainId;
import java.util.UUID;

public class CourseId extends DomainId {
    public CourseId(UUID value) {
        super(value);
    }
}
