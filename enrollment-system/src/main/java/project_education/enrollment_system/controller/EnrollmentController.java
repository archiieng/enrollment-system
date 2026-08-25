// respond to HTTP request from user
package project_education.enrollment_system.controller;

import jakarta.persistence.Id;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project_education.enrollment_system.main_folders.CompleteEnrollmentRequest;
import project_education.enrollment_system.main_folders.Enrollment;
import project_education.enrollment_system.service.EnrollmentService;

import java.util.List;

@RestController
@RequestMapping("/enrollment")
public class EnrollmentController {

    private final Logger log = LoggerFactory.getLogger(EnrollmentController.class);

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enrollment> getEnrollementById(
            @PathVariable("id") Long id // /id передается здесь
    ){
        log.info("Called getReservationByID: id" + id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(enrollmentService.getEnrollementById(id));
    }

    @GetMapping()
    public ResponseEntity<List<Enrollment>> getEnrollement(
            @RequestParam(required = false) Long studentId,
            @RequestParam(required = false) Long courseId
    ){
        log.info("Called getEnrollment, studentId={}, courseId={}", studentId, courseId);
        if(studentId != null){
            return ResponseEntity.ok(enrollmentService.findEnrollmentsByStudentId(studentId));
        }
        if(courseId != null){
            return ResponseEntity.ok(enrollmentService.findEnrollmentsByCourseId(courseId));
        }
        return ResponseEntity.ok(enrollmentService.findAllEnrollment());
    }

    @PostMapping
    public ResponseEntity<Enrollment> createEnrollment(
            @RequestBody @Valid Enrollment enrollmentToCreate
    ){
        log.info("Called createEnrollment");
        return ResponseEntity.status(201)
                .header("Access-Control-Allow-Origin", "*")
                .body(enrollmentService.createEnrollment(enrollmentToCreate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollment> updateEnrollment(
            @PathVariable("id") Long id,
            @RequestBody @Valid Enrollment enrollmentToUpdate
    ){
        log.info("Called updateEnrollment id={}, enrollmentToUpdate={}", id, enrollmentToUpdate);
        var updated = enrollmentService.updateEnrollment(id, enrollmentToUpdate);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Enrollment> deleteEnrollment(
            @PathVariable("id") Long id
    ){
        log.info("Called deleteEnrollment id={}", id);

        enrollmentService.droppedEnrollment(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<Enrollment> completeEnrollment(
            @PathVariable Long id,
            @RequestBody CompleteEnrollmentRequest request
    ){
        log.info("Called updateEnrollment id={}", id, request.grade());
        var enrollment = enrollmentService.completeEnrollment(id, request.grade());
        return ResponseEntity.ok(enrollment);
    }

}
