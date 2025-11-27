package co.my.ed.space.application.query.access;

import co.my.ed.space.application.dto.AccessResult;
import co.my.ed.space.application.shared.ContentAccessCoordinator;
import co.my.ed.space.domain.model.course.Lesson;
import co.my.ed.space.domain.service.ContentAccessPolicy;

public class CanStudentAccessLessonHandler {
    private final ContentAccessPolicy policy;
    private final ContentAccessCoordinator coordinator;

    public CanStudentAccessLessonHandler(
            ContentAccessPolicy policy,
            ContentAccessCoordinator coordinator
    ) {
        this.policy = policy;
        this.coordinator = coordinator;
    }

    public AccessResult handle(CanStudentAccessLessonQuery query) {

        var base = coordinator.loadEnrolmentAndCourse(query.now(), query.studentId(), query.courseId());

        if (!base.allowed()) {
            return AccessResult.failure(base.reason());
        }

        Lesson lesson = base.course().getLessonById(query.lessonId()).orElse(null);

        if (lesson == null) {
            return AccessResult.failure(AccessDenialReason.LESSON_NOT_FOUND);
        }

        if(!policy.canAccessLesson(
                query.now(),
                base.enrolment(),
                base.course(),
                lesson
        )) {
            return AccessResult.failure(AccessDenialReason.LESSON_NOT_AVAILABLE_YET);
        }

        return AccessResult.success();
    }
}