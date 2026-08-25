package project_education.enrollment_system.controller.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import project_education.enrollment_system.entity.EnrollmentEntity;
import project_education.enrollment_system.model.EnrollmentStatus;

import java.util.List;

public interface EnrollmentRepository
        extends JpaRepository<EnrollmentEntity, Long> {

    List<EnrollmentEntity> findByStudentId(Long studentId);
    List<EnrollmentEntity> findByCourseId(Long courseId);

    @Modifying
    @Query("update EnrollmentEntity r set r.status = :status where r.id = :id")

    void setStatus(
            @Param("id")Long id,
            @Param("status") EnrollmentStatus enrollmentStatus
    );
}