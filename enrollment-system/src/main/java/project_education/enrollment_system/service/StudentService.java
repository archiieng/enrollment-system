package project_education.enrollment_system.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import project_education.enrollment_system.controller.repository.StudentRepository;
import project_education.enrollment_system.entity.StudentEntity;
import project_education.enrollment_system.main_folders.Student;

import java.util.List;

@Service
public class StudentService {
    Logger log = LoggerFactory.getLogger(StudentService.class);
    @PersistenceContext
    private EntityManager em;

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student getStudentById(Long id) {
        StudentEntity studentEntity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " does not exist"));
        return toDomainStudent(studentEntity);
    }


    public List<Student> findAllStudents() {
        List<StudentEntity> allEntities = repository.findAll();
        return allEntities.stream()
                .map(this::toDomainStudent).toList();
    }

    public Student createStudent(Student studentToCreate) {
        var entityToSave = new StudentEntity(
                null,
                studentToCreate.fullName(),
                studentToCreate.email(),
                studentToCreate.groupName()
        );
        var savedEntity = repository.save(entityToSave);
        return toDomainStudent(savedEntity);
    }

    public Student updateStudent(Long id, @Valid Student studentToUpdate) {
        var studentEntity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " does not exist"));
        var studentToSave =  new StudentEntity(
                studentEntity.getId(),
                studentToUpdate.fullName(),
                studentToUpdate.email(),
                studentToUpdate.groupName()
        );
        var updated = repository.save(studentToSave);
        return toDomainStudent(updated);
    }

    @Transactional
    public void droppedStudent(Long id) {
        var student = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " does not exist"));
        log.info("Succesfully dropped");
        repository.deleteById(id);
    }

    private Student toDomainStudent(
            StudentEntity student
    ){
        return new Student(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                student.getGroupName()
        );
    }
}
