package project_education.enrollment_system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "course")
public class CourseEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "title")
    private String title;
    @Column(name = "instructor_name")
    private String instructorName;
    @Column(name = "credits")
    private int credits;
    @Column(name = "max_capacity")
    private int maxCapacity;


    public CourseEntity() {
    }

    public CourseEntity(Long id, String title, String instructorName, int credits, int maxCapacity) {
        this.id = id;
        this.title = title;
        this.instructorName = instructorName;
        this.credits = credits;
        this.maxCapacity = maxCapacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
}
