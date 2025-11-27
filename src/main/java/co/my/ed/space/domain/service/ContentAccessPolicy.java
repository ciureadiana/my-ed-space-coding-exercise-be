package co.my.ed.space.domain.service;

import co.my.ed.space.domain.model.course.Course;
import co.my.ed.space.domain.model.course.Lesson;
import co.my.ed.space.domain.model.enrolment.Enrolment;

import java.time.LocalDateTime;

public class ContentAccessPolicy {
    public boolean canAccessCourse(LocalDateTime now, Enrolment enrolment, Course course) {
        return enrolment.isActive(now) && course.hasStarted(now);
    }

    public boolean canAccessLesson(LocalDateTime now, Enrolment enrolment, Course course, Lesson lesson) {
        return canAccessCourse(now, enrolment, course)
                && lesson.isAvailableAt(now);
    }

    public boolean canAccessHomework(LocalDateTime now, Enrolment enrolment, Course course) {
        return canAccessCourse(now, enrolment, course);
    }

    public boolean canAccessPrepMaterial(LocalDateTime now, Enrolment enrolment, Course course) {
        return canAccessCourse(now, enrolment, course);
    }
}
