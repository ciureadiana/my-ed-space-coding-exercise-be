package co.my.ed.space.domain.model.course;

import java.time.LocalDateTime;

public class PrepMaterial {
    private final PrepMaterialId id;
    private String title;

    public PrepMaterial(PrepMaterialId id, String title) {
        this.id = id;
        this.title = title;
    }

    public PrepMaterialId getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
