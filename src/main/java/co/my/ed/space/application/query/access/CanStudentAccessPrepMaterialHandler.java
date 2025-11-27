package co.my.ed.space.application.query.access;

import co.my.ed.space.application.dto.AccessResult;
import co.my.ed.space.application.shared.ContentAccessCoordinator;
import co.my.ed.space.domain.service.ContentAccessPolicy;

public class CanStudentAccessPrepMaterialHandler {

    private final ContentAccessPolicy policy;
    private final ContentAccessCoordinator coordinator;

    public CanStudentAccessPrepMaterialHandler(
            ContentAccessPolicy policy,
            ContentAccessCoordinator coordinator
    ) {
        this.policy = policy;
        this.coordinator = coordinator;
    }

    public AccessResult handle(CanStudentAccessPrepMaterialQuery query) {
//        if (query.studentId() == null || query.courseId() == null || query.materialId() == null || query.now() == null) {
//            return false;
//        }

        var base = coordinator.loadEnrolmentAndCourse(query.now(), query.studentId(), query.courseId());

        if (!base.allowed()) {
            return AccessResult.failure(base.reason());
        }

        var prepMaterial = base.course().getPrepMaterialById(query.materialId()).orElse(null);

        if (prepMaterial == null) {
            return AccessResult.failure(AccessDenialReason.PREP_MATERIAL_NOT_FOUND);
        }

        if (!policy.canAccessPrepMaterial(query.now(), base.enrolment(), base.course())) {
            return AccessResult.failure(AccessDenialReason.PREP_MATERIAL_NOT_AVAILABLE_YET);
        }

        return AccessResult.success();
    }
}