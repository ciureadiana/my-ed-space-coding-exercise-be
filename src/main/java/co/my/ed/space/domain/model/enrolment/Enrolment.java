package co.my.ed.space.domain.model.enrolment;

import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.student.StudentId;

import java.time.LocalDateTime;

public class Enrolment {
    private final EnrolmentId id;
    private final StudentId studentId;
    private final CourseId courseId;
    private final LocalDateTime enrolledAt;
    private LocalDateTime endDateTime;

    public Enrolment(
            EnrolmentId id,
            StudentId studentId,
            CourseId courseId,
            LocalDateTime enrolledAt,
            LocalDateTime endDateTime
    ) {
        if (endDateTime != null) {
            if (endDateTime.isBefore(enrolledAt)) {
                throw new IllegalStateException("End date cannot be before enrolled date");
            }

            if (endDateTime.isEqual(enrolledAt)) {
                throw new IllegalStateException("End date cannot be the same as enrolled date");
            }
        }

        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrolledAt = enrolledAt;
        this.endDateTime = endDateTime;
    }

    public EnrolmentId getId() {
        return id;
    }

    public StudentId getStudentId() {
        return studentId;
    }

    public CourseId getCourseId() {
        return courseId;
    }

    public LocalDateTime getEnrolledAt() {
        return enrolledAt;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public boolean isActive(LocalDateTime now) {
        return !now.isBefore(enrolledAt)
                && (endDateTime == null || now.isBefore(endDateTime));
    }

    public boolean isCompleted(LocalDateTime now) {
        return endDateTime != null && !now.isBefore(endDateTime);
    }

    public void changeEndDate(LocalDateTime newEndDateTime) {
        this.endDateTime = newEndDateTime;
    }
}
