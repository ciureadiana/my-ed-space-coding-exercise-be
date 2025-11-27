package co.my.ed.space.domain.port.out;

import co.my.ed.space.domain.model.course.Course;
import co.my.ed.space.domain.model.course.CourseId;

import java.util.Optional;

public interface CourseRepository {
   void save(Course course);

   Optional<Course> findById(CourseId id);
}
