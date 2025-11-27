package co.my.ed.space.application.query.access;

import co.my.ed.space.application.dto.AccessResult;
import co.my.ed.space.application.shared.ContentAccessCoordinator;
import co.my.ed.space.domain.service.ContentAccessPolicy;

public class CanStudentAccessHomeworkHandler {

    private final ContentAccessPolicy policy;
    private final ContentAccessCoordinator coordinator;

    public CanStudentAccessHomeworkHandler(
            ContentAccessPolicy policy,
            ContentAccessCoordinator coordinator
    ) {
        this.policy = policy;
        this.coordinator = coordinator;
    }

    public AccessResult handle(CanStudentAccessHomeworkQuery query) {
//        if (query.studentId() == null || query.courseId() == null || query.homeworkId() == null || query.now() == null) {
//            return false;
//        }

        var base = coordinator.loadEnrolmentAndCourse(query.now(), query.studentId(), query.courseId());

        if (!base.allowed()) {
            return AccessResult.failure(base.reason());
        }

        var homeworkAssignment = base.course().getHomeworkAssignmentById(query.homeworkId()).orElse(null);

        if (homeworkAssignment == null) {
            return AccessResult.failure(AccessDenialReason.HOMEWORK_NOT_FOUND);
        }

        if (!policy.canAccessHomework(query.now(), base.enrolment(), base.course())) {
            return AccessResult.failure(AccessDenialReason.HOMEWORK_NOT_AVAILABLE_YET);
        }

        return AccessResult.success();
    }
}
