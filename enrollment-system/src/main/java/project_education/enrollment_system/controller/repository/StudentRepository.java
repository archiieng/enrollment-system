package project_education.enrollment_system.controller.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import project_education.enrollment_system.entity.StudentEntity;

public interface StudentRepository
        extends JpaRepository<StudentEntity, Long> {


}
