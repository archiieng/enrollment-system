package project_education.enrollment_system.controller.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project_education.enrollment_system.entity.CourseEntity;
import project_education.enrollment_system.main_folders.Course;

public interface CourseRepository extends JpaRepository<CourseEntity,Long> {

}
