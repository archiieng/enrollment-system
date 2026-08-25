package project_education.enrollment_system.main_folders;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;

public record Student(
        @Null
        Long id,
        @NotNull
        String fullName,
        @NotNull
        String email,
        @NotNull
        String groupName
) {
}
