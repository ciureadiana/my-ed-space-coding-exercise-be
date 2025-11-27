package co.my.ed.space.domain.model.course;

import java.time.LocalDateTime;

public class Lesson {
    private LessonId id;
    private String title;
    private String description;
    private LocalDateTime scheduledStartDateTime;

    public Lesson(LessonId id, String title, String description, LocalDateTime scheduledStartDateTime) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.scheduledStartDateTime = scheduledStartDateTime;
    }

    public LessonId getId() {
        return id;
    }

    public LocalDateTime getScheduledStartDateTime() {
        return scheduledStartDateTime;
    }

    public boolean isAvailableAt(LocalDateTime now) {
        return !now.isBefore(scheduledStartDateTime);
    }
}
