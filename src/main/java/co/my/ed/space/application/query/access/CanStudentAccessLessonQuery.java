package co.my.ed.space.application.query.access;

import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.course.LessonId;
import co.my.ed.space.domain.model.student.StudentId;
import java.time.LocalDateTime;

public record CanStudentAccessLessonQuery(
        StudentId studentId,
        CourseId courseId,
        LessonId lessonId,
        LocalDateTime now
) {}
