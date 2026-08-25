package project_education.enrollment_system.controller;


import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project_education.enrollment_system.main_folders.Course;
import project_education.enrollment_system.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    Logger log = LoggerFactory.getLogger(CourseController.class);
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(
            @PathVariable Long id
    ){
        log.info("Call getCourseById, id={}", id);
        return ResponseEntity.status(HttpStatus.OK).body(courseService.getCourseById(id));
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses(){
        log.info("Call getAllCourses");
        return ResponseEntity.ok(courseService.findAllCourse());
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(
            @RequestBody @Valid Course courseToCreate
    ){
        log.info("Call createCourse, courseToCreate={}", courseToCreate);
        return ResponseEntity.status(201).body(courseService.createCourse(courseToCreate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(
            @PathVariable Long id,
            @RequestBody @Valid Course courseToUpdate
    ){
        log.info("Call updateCourse, courseToUpdate={}", courseToUpdate);
        Course update = courseService.updateCourse(id, courseToUpdate);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Course> deleteCourse(
            @PathVariable Long id
    ){
        log.info("Call deleteCourse, id={}", id);
        courseService.droppedCourse(id);
        return ResponseEntity.noContent().build();
    }


}
