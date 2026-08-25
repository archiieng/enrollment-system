package project_education.enrollment_system.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import project_education.enrollment_system.controller.repository.CourseRepository;
import project_education.enrollment_system.entity.CourseEntity;
import project_education.enrollment_system.main_folders.Course;

import java.util.List;

@Service
public class CourseService {
    Logger log = LoggerFactory.getLogger(CourseService.class);
    @PersistenceContext
    private EntityManager em;

    private final CourseRepository repository;

    public CourseService(CourseRepository repository){
        this.repository = repository;
    }

    public Course getCourseById(Long id) {
        CourseEntity courseEntity = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Course with id " + id + " does not exist"));
        return toDomainCourse(courseEntity);
    }

    public List<Course> findAllCourse() {
        List<CourseEntity> courseEntities = repository.findAll();
        return courseEntities.stream()
                .map(this::toDomainCourse).toList();
    }

    public Course createCourse(@Valid Course courseToCreate) {
        var entityToCreate = new CourseEntity(
                null,
                courseToCreate.title(),
                courseToCreate.instructorName(),
                courseToCreate.credits(),
                courseToCreate.maxCapacity()
        );
        var  courseEntity = repository.save(entityToCreate);
        return toDomainCourse(courseEntity);
    }

    public Course updateCourse(Long id, @Valid Course courseToUpdate) {
        var courseEntity = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Course with id " + id + " does not exist"));
        var entityToUpdate = new CourseEntity(
                courseEntity.getId(),
                courseEntity.getTitle(),
                courseToUpdate.instructorName(),
                courseToUpdate.credits(),
                courseToUpdate.maxCapacity()
        );
        var updated =  repository.save(entityToUpdate);
        return toDomainCourse(updated);
    }

    @Transactional
    public void droppedCourse(Long id) {
        var courseEntity = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Course with id " + id + " does not exist"));
        log.info("Successfully dropped");
        repository.deleteById(id);
    }

    private Course toDomainCourse(
            CourseEntity course
    ){
        return new Course(
                course.getId(),
                course.getTitle(),
                course.getInstructorName(),
                course.getCredits(),
                course.getMaxCapacity()
        );
    }

}
