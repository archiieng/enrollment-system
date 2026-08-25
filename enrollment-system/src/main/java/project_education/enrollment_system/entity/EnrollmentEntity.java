package project_education.enrollment_system.entity;

import jakarta.persistence.*;
import project_education.enrollment_system.model.EnrollmentGrade;
import project_education.enrollment_system.model.EnrollmentStatus;

import java.time.LocalDate;

@Table(name = "enrollment")
@Entity

public class EnrollmentEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "student_id")
    private Long studentId;
    @Column(name = "course_id", nullable = false)
    private Long courseId;
    @Column(name = "enrollment_date", nullable = false)
    private LocalDate enrollmentDate;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private EnrollmentStatus status;
    @Enumerated(EnumType.STRING)
    @Column(name = "grade", nullable = false)
    private EnrollmentGrade grade;

    public EnrollmentEntity() {
    }

    public EnrollmentEntity(
            Long id,
            Long studentId,
            Long courseId,
            LocalDate enrollmentDate,
            EnrollmentStatus status,
            EnrollmentGrade grade
    ) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
        this.grade = grade;
    }

    public  Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    public EnrollmentGrade getGrade() {
        return grade;
    }

    public void setGrade(EnrollmentGrade grade) {
        this.grade = grade;
    }
}
