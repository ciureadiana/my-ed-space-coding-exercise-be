package co.my.ed.space.testsupport.fakes;

import co.my.ed.space.domain.model.course.Course;
import co.my.ed.space.domain.model.course.CourseId;
import co.my.ed.space.domain.port.out.CourseRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FakeCourseRepository implements CourseRepository {
    private final List<Course> stored = new ArrayList<>();

    @Override
    public void save(Course course) {
        stored.add(course);
    }

    @Override
    public Optional<Course> findById(CourseId id) {
        return stored.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }
}
