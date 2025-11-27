package co.my.ed.space.application.shared;

import co.my.ed.space.application.query.access.AccessDenialReason;
import co.my.ed.space.domain.model.course.Course;
import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.student.StudentId;
import co.my.ed.space.domain.port.out.CourseRepository;
import co.my.ed.space.domain.port.out.EnrolmentRepository;
import co.my.ed.space.domain.service.ContentAccessPolicy;

import java.time.LocalDateTime;

public class ContentAccessCoordinator {
    private final EnrolmentRepository enrolmentRepo;
    private final CourseRepository courseRepo;
    private final ContentAccessPolicy policy;

    public ContentAccessCoordinator(
            EnrolmentRepository enrolmentRepo,
            CourseRepository courseRepo,
            ContentAccessPolicy policy
    ) {
        this.enrolmentRepo = enrolmentRepo;
        this.courseRepo = courseRepo;
        this.policy = policy;
    }

    public Result loadEnrolmentAndCourse(
            LocalDateTime now,
            StudentId studentId,
            CourseId courseId
    ) {
        var enrolment = enrolmentRepo
                .findActiveByStudentAndCourse(studentId, courseId)
                .orElse(null);

        if (enrolment == null) {
            return Result.failure(AccessDenialReason.NOT_ENROLLED);
        }

        var course = courseRepo.findById(courseId)
                .orElse(null);

        if (course == null) {
            return Result.failure(AccessDenialReason.COURSE_NOT_FOUND);
        }

        if (!policy.canAccessCourse(now, enrolment, course)) {
            return Result.failure(AccessDenialReason.COURSE_NOT_STARTED);
        }

        return Result.success(enrolment, course);
    }

    public record Result(
            boolean allowed,
            Enrolment enrolment,
            Course course,
            AccessDenialReason reason
    ) {
        public static Result failure(AccessDenialReason reason) {
            return new Result(false, null, null, reason);
        }

        public static Result success(Enrolment enrolment, Course course) {
            return new Result(true, enrolment, course, null);
        }
    }
}
