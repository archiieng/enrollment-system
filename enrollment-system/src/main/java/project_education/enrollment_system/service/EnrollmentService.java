package project_education.enrollment_system.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import project_education.enrollment_system.entity.EnrollmentEntity;
import project_education.enrollment_system.controller.repository.EnrollmentRepository;
import project_education.enrollment_system.main_folders.Enrollment;
import project_education.enrollment_system.model.EnrollmentGrade;
import project_education.enrollment_system.model.EnrollmentStatus;
import project_education.enrollment_system.service.CourseService;
import project_education.enrollment_system.controller.repository.CourseRepository;


import java.util.*;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class EnrollmentService {
    private static final Logger log = LoggerFactory.getLogger(EnrollmentService.class);
    private final EnrollmentRepository repository;
    private final CourseService courseService;
    private final CourseRepository courseRepository;

    public EnrollmentService(
            EnrollmentRepository repository,
            CourseService courseService,
            CourseRepository courseRepository) {
        this.repository = repository;
        this.courseService = courseService;
        this.courseRepository = courseRepository;
    }

    public Enrollment getEnrollementById(
            Long id
    ) {
        EnrollmentEntity enrollmentEntity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enrollment with id " + id + " does not exist"));

        return toDomainEnrollment(enrollmentEntity);
    }

    public List<Enrollment> findAllEnrollment() {
        List<EnrollmentEntity> allEntities =  repository.findAll(); //возвращается все сущности которые находится в базе данный

        return allEntities.stream()
                .map(it ->
                        new Enrollment(
                                it.getId(),
                                it.getStudentId(),
                                it.getCourseId(),
                                it.getEnrollmentDate(),
                                it.getStatus(),
                                it.getGrade()
                        )
                ).toList();
    }
    public List<Enrollment> findEnrollmentsByStudentId(Long studentId){
        var entities =  repository.findByStudentId(studentId);
        return entities.stream()
                .map(this::toDomainEnrollment)
                .toList();
    }

    public List<Enrollment> findEnrollmentsByCourseId(Long courseId){
        var entities =  repository.findByCourseId(courseId);
        return entities.stream()
                .map(this::toDomainEnrollment)
                .toList();
    }

    public Enrollment createEnrollment(Enrollment enrollmentToCreate) {
        if(enrollmentToCreate.status() != null){
            throw new IllegalArgumentException("Status should be null");
        }

        var entityToSave = new EnrollmentEntity(
                null,
                enrollmentToCreate.studentId(),
                enrollmentToCreate.courseId(),
                enrollmentToCreate.enrollmentDate(),
                EnrollmentStatus.ACTIVE,
                EnrollmentGrade.NOT_GRADED
        );
        var isConflict = isEnrollmentConflict(entityToSave);
        if(isConflict){
            throw new IllegalArgumentException("Enrollment conflict");
        }
        checkCourseCapacity(enrollmentToCreate.courseId());
        var savedEntity = repository.save(entityToSave);
        return toDomainEnrollment(savedEntity);
    };

    public Enrollment updateEnrollment(
            Long id,
            Enrollment enrollmentToUpdate
    ) {
        var enrollmentEntity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enrollment with id " + id + " does not exist"));

        if(enrollmentEntity.getStatus() != EnrollmentStatus.ACTIVE){
            throw new IllegalArgumentException("Status should be ACTIVE");
        }
        var enrollmentToSave = new EnrollmentEntity(
                enrollmentEntity.getId(),
                enrollmentToUpdate.studentId(),
                enrollmentToUpdate.courseId(),
                enrollmentToUpdate.enrollmentDate(),
                EnrollmentStatus.ACTIVE,
                EnrollmentGrade.NOT_GRADED
        );

        var updatedEntity = repository.save(enrollmentToSave);
        return toDomainEnrollment(updatedEntity);
    }

    @Transactional
    public void droppedEnrollment(Long id) {
        var enrollment = repository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Enrollment with id " + id + " does not exist"));
        if(enrollment.getStatus() == EnrollmentStatus.COMPLETED){
            throw new IllegalStateException("Cannot dropped enrollment because it is completed. Contact manager");
        }
        if(enrollment.getStatus() == EnrollmentStatus.DROPPED){
            throw new IllegalStateException("Cannot drop the course, it is already dropped. Contact manager");
        }
        repository.setStatus(id, EnrollmentStatus.DROPPED);
        log.info("Enrollment with id {} has been dropped", id);

    }

    public Enrollment completeEnrollment(Long id, EnrollmentGrade grade) {
        var enrollmentEntity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enrollment with id " + id + " does not exist"));

        if (enrollmentEntity.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new IllegalStateException("Cannot complete enrollment with status " + enrollmentEntity.getStatus());
        }
        if (grade == null || grade == EnrollmentGrade.NOT_GRADED) {
            throw new IllegalArgumentException("A real grade is required to complete an enrollment");
        }

        enrollmentEntity.setStatus(EnrollmentStatus.COMPLETED);
        enrollmentEntity.setGrade(grade);
        repository.save(enrollmentEntity);
        return toDomainEnrollment(enrollmentEntity);
    }

    private boolean isEnrollmentConflict( // погружемся в память
            EnrollmentEntity enrollment
    ){
        var allEnrollments = repository.findAll();
        for(EnrollmentEntity e: allEnrollments){
            if(enrollment.getId() != null && enrollment.getId().equals(e.getId())){
                continue;
            }
            if(!enrollment.getStudentId().equals(e.getStudentId())){
                continue;
            }
            if(!enrollment.getCourseId().equals(e.getCourseId())){
                continue;
            }
            if(!enrollment.getStatus().equals(EnrollmentStatus.COMPLETED)){
                continue;   
            }
            return true;
        }
        return false;
    }
    private Enrollment toDomainEnrollment(
            EnrollmentEntity enrollment
    ){
        return new Enrollment(
                enrollment.getId(),
                enrollment.getStudentId(),
                enrollment.getCourseId(),
                enrollment.getEnrollmentDate(),
                enrollment.getStatus(),
                enrollment.getGrade()
        );
    }
    public void checkCourseCapacity(
            Long courseId
    ){
        var course = courseService.getCourseById(courseId);

        var allEnrollments = repository.findAll();
        int activeAccount = 0;
        for(EnrollmentEntity e: allEnrollments){
            if(!courseId.equals(e.getCourseId())){
                continue;
            }
            if(!e.getStatus().equals(EnrollmentStatus.ACTIVE)){
                continue;
            }
            activeAccount++;
        }
        if(activeAccount >= course.maxCapacity()){
            throw new IllegalStateException("Course " + courseId + " has reached the maximum capacity");
        }
    }

}
