package co.my.ed.space.application.query;

import co.my.ed.space.application.dto.AccessResult;
import co.my.ed.space.application.query.access.AccessDenialReason;
import co.my.ed.space.application.query.access.CanStudentAccessPrepMaterialHandler;
import co.my.ed.space.application.query.access.CanStudentAccessPrepMaterialQuery;
import co.my.ed.space.application.shared.ContentAccessCoordinator;
import co.my.ed.space.domain.model.course.*;
import co.my.ed.space.domain.model.enrolment.Enrolment;
import co.my.ed.space.domain.model.enrolment.EnrolmentId;
import co.my.ed.space.domain.model.student.StudentId;
import co.my.ed.space.domain.service.ContentAccessPolicy;
import co.my.ed.space.testsupport.fakes.FakeCourseRepository;
import co.my.ed.space.testsupport.fakes.FakeEnrolmentRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CanStudentAccessPrepMaterialTest {
    @Test
    void shouldSucceedIfEnrolledActiveCourseStartedAndHomeworkExists() {
        FakeEnrolmentRepository enrolmentRepository = new FakeEnrolmentRepository();
        FakeCourseRepository courseRepo = new FakeCourseRepository();
        ContentAccessPolicy policy = new ContentAccessPolicy();
        ContentAccessCoordinator coordinator = new ContentAccessCoordinator(enrolmentRepository, courseRepo, policy);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        PrepMaterialId prepMaterialId = new PrepMaterialId(UUID.randomUUID());

        List<PrepMaterial> prepMaterials = new ArrayList<>();
        PrepMaterial prepMaterial = new PrepMaterial(prepMaterialId, "Prep Material Assignment 1");
        prepMaterials.add(prepMaterial);

        Course course =  new Course(
                courseId,
                "Test Course",
                "A Test Course description",
                LocalDateTime.now(),
                LocalDateTime.now().plusDays(3),
                new ArrayList<>(),
                new ArrayList<>(),
                prepMaterials
        );

        courseRepo.save(course);

        Enrolment enrolment = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                studentId,
                courseId,
                LocalDateTime.now(),
                LocalDateTime.now().plusDays(10)
        );

        enrolmentRepository.save(enrolment);

        CanStudentAccessPrepMaterialHandler handler = new CanStudentAccessPrepMaterialHandler(policy, coordinator);

        CanStudentAccessPrepMaterialQuery query = new CanStudentAccessPrepMaterialQuery(
                studentId,
                courseId,
                prepMaterialId,
                LocalDateTime.now()
        );

        AccessResult result = handler.handle(query);

        assertTrue(result.allowed());
        assertNull(result.reason());
    }

    @Test
    void shouldFailIfPrepMaterialIdIsNotFoundInCourse() {
        FakeEnrolmentRepository enrolmentRepository = new FakeEnrolmentRepository();
        FakeCourseRepository courseRepo = new FakeCourseRepository();
        ContentAccessPolicy policy = new ContentAccessPolicy();
        ContentAccessCoordinator coordinator = new ContentAccessCoordinator(enrolmentRepository, courseRepo, policy);

        StudentId studentId = new StudentId(UUID.randomUUID());
        CourseId courseId = new CourseId(UUID.randomUUID());
        PrepMaterialId prepMaterialId = new PrepMaterialId(UUID.randomUUID());

        Course course =  new Course(
                courseId,
                "Test Course",
                "A Test Course description",
                LocalDateTime.now(),
                LocalDateTime.now().plusDays(5),
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        courseRepo.save(course);

        Enrolment enrolment = new Enrolment(
                new EnrolmentId(UUID.randomUUID()),
                studentId,
                courseId,
                LocalDateTime.now().minusDays(7),
                LocalDateTime.now().plusDays(10)
        );

        enrolmentRepository.save(enrolment);

        CanStudentAccessPrepMaterialHandler handler = new CanStudentAccessPrepMaterialHandler(policy, coordinator);

        CanStudentAccessPrepMaterialQuery query = new CanStudentAccessPrepMaterialQuery(
                studentId,
                courseId,
                prepMaterialId,
                LocalDateTime.now()
        );

        AccessResult result = handler.handle(query);

        assertFalse(result.allowed());
        assertEquals(AccessDenialReason.PREP_MATERIAL_NOT_FOUND, result.reason());
    }
}
