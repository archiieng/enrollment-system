package project_education.enrollment_system.main_folders;

public record Course(
        Long id,
        String title,
        String instructorName,
        int credits,
        int maxCapacity
) {
}
