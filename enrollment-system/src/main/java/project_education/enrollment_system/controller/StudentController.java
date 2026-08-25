package project_education.enrollment_system.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project_education.enrollment_system.main_folders.Student;
import project_education.enrollment_system.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final Logger log = LoggerFactory.getLogger(StudentController.class);
    private final StudentService studentService;

    public StudentController(StudentService studentService){this.studentService = studentService;}

    @GetMapping("/id")
    public ResponseEntity<Student> getStudentById(
            @PathVariable Long id
    ){
        log.info("Called getStudentById, id={}", id);
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
    }

    @GetMapping()
    public ResponseEntity<List<Student>> getAllStudents(){
        log.info("Called getAllStudents");
        return ResponseEntity.ok(studentService.findAllStudents());
    }

    @PostMapping
    public ResponseEntity<Student> createStudent (@RequestBody @Valid Student studentToCreate){
        log.info("Called createStudent, studentToCreate={}", studentToCreate);
        return ResponseEntity.status(201).body(studentService.createStudent(studentToCreate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody @Valid Student studentToUpdate){
        log.info("Called updateStudent, id={}", id);
        Student updated = studentService.updateStudent(id, studentToUpdate);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Student> deleteStudent(
            @PathVariable Long id
    ){
        log.info("Called deleteStudent, id={}", id);
        studentService.droppedStudent(id);
        return ResponseEntity.noContent().build();
    }
}
