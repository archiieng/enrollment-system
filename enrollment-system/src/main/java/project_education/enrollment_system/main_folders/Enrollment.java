package project_education.enrollment_system.main_folders;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import project_education.enrollment_system.model.EnrollmentGrade;
import project_education.enrollment_system.model.EnrollmentStatus;

import java.time.LocalDate;

public record Enrollment(
        @Null
        Long id,
        @NotNull
        Long studentId,
        @NotNull
        Long courseId,
        @FutureOrPresent
        @NotNull
        LocalDate enrollmentDate,
        EnrollmentStatus status,
        EnrollmentGrade grade
) {
}
