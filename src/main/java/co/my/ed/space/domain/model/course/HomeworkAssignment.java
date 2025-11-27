package co.my.ed.space.domain.model.course;

public class HomeworkAssignment {
    private HomeworkAssignmentId id;
    private String title;

    public HomeworkAssignment(HomeworkAssignmentId id, String title) {
        this.id = id;
        this.title = title;
    }

    public HomeworkAssignmentId getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
