package co.my.ed.space.domain.model.course;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Course {

    private final CourseId id;
    private final String title;
    private final String description;
    private final LocalDateTime startDateTime;
    private final LocalDateTime endDateTime;

    private final List<Lesson> lessons = new ArrayList<>();
    private final List<HomeworkAssignment> homeworkAssignments = new ArrayList<>();
    private final List<PrepMaterial> prepMaterials = new ArrayList<>();

    public Course(
            CourseId id,
            String title,
            String description,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime,
            List<Lesson> lessons,
            List<HomeworkAssignment> homeworkAssignments,
            List<PrepMaterial> prepMaterials
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.lessons.addAll(lessons);
        this.homeworkAssignments.addAll(homeworkAssignments);
        this.prepMaterials.addAll(prepMaterials);
    }

    public CourseId getId() {
        return id;
    }

    public boolean hasStarted(LocalDateTime now) {
        return !now.isBefore(startDateTime);
    }

    public boolean isInProgress(LocalDateTime now) {
        return hasStarted(now) && (endDateTime == null || now.isBefore(endDateTime));
    }

    public Optional<Lesson> getLessonById(LessonId id) {
        return lessons.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst();
    }

    public Optional<HomeworkAssignment> getHomeworkAssignmentById(HomeworkAssignmentId id) {
        return homeworkAssignments.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst();
    }

    public Optional<PrepMaterial> getPrepMaterialById(PrepMaterialId id) {
        return prepMaterials.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst();
    }

    public List<Lesson> getLessons() {
        return List.copyOf(lessons);
    }

    public List<HomeworkAssignment> getHomeworkAssignments() {
        return List.copyOf(homeworkAssignments);
    }

    public List<PrepMaterial> getPrepMaterials() {
        return List.copyOf(prepMaterials);
    }
}