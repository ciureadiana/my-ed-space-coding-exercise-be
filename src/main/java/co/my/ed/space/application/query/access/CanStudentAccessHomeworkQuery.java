package co.my.ed.space.application.query.access;

import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.course.HomeworkAssignmentId;
import co.my.ed.space.domain.model.student.StudentId;
import java.time.LocalDateTime;

public record CanStudentAccessHomeworkQuery(
        StudentId studentId,
        CourseId courseId,
        HomeworkAssignmentId homeworkId,
        LocalDateTime now
) {}
