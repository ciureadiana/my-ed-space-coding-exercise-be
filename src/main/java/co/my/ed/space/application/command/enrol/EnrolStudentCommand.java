package co.my.ed.space.application.command.enrol;

import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.student.StudentId;
import java.time.LocalDateTime;

public record EnrolStudentCommand(
        StudentId studentId,
        CourseId courseId,
        LocalDateTime enrolledAt,
        LocalDateTime endDateTime
) {}