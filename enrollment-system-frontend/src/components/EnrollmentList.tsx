import { useState, useEffect } from "react";

type Student = {
    id: number;
    fullName: string;
    email: string;
    groupName: string;
};

type Course = {
    id: number;
    title: string;
    instructorName: string;
    credits: number;
    maxCapacity: number;
};

type Enrollment = {
    id: number;
    studentId: number;
    courseId: number;
    enrollmentDate: string;
    status: string;
    grade: string;
};

function EnrollmentList() {
    const [enrollments, setEnrollments] = useState<Enrollment[]>([]);
    const [students, setStudents] = useState<Student[]>([]);
    const [courses, setCourses] = useState<Course[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);
    const [actionError, setActionError] = useState<string | null>(null);
    const [selectedGrades, setSelectedGrades] = useState<Record<number, string>>({});

    function loadData() {
        setLoading(true);
        Promise.all([
            fetch("http://localhost:8081/enrollment").then((r) => r.json()),
            fetch("http://localhost:8081/student").then((r) => r.json()),
            fetch("http://localhost:8081/course").then((r) => r.json()),
        ])
            .then(([enrollmentData, studentData, courseData]) => {
                setEnrollments(enrollmentData);
                setStudents(studentData);
                setCourses(courseData);
                setLoading(false);
            })
            .catch((err) => {
                setError(err.message);
                setLoading(false);
            });
    }

    useEffect(() => {
        loadData();
    }, []);


    function handleDrop(id: number) {
        setActionError(null);
        fetch(`http://localhost:8081/enrollment/${id}`, { method: "DELETE" })
            .then((response) => {
                if (!response.ok) {
                    throw new Error("Failed to drop enrollment");
                }
                loadData();
            })
            .catch((err) => setActionError(err.message));
    }

    function handleComplete(id: number) {
        const grade = selectedGrades[id];

        if (!grade) {
            setActionError("Please select a grade before completing.");
            return;
        }

        setActionError(null);

        fetch(`http://localhost:8081/enrollment/${id}/approve`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                grade: grade
            })
        })
            .then(async (response) => {
                if (!response.ok) {
                    const errorBody = await response.json();

                    console.log("Backend error:", errorBody);

                    throw new Error(
                        errorBody.message || "Failed to complete enrollment"
                    );
                }

                loadData();
            })
            .catch((err) => {
                setActionError(err.message);
            });
    }

    if (loading) return <p>Loading enrollments...</p>;
    if (error) return <p>Error: {error}</p>;

    return (
        <div>
            <h3>Enrollments</h3>

            {actionError && (
                <p style={{ color: "red" }}>
                    {actionError}
                </p>
            )}

            <ul>
                {enrollments.map((enrollment) => {
                    const student = students.find(
                        (s) => s.id === enrollment.studentId
                    );

                    const course = courses.find(
                        (c) => c.id === enrollment.courseId
                    );

                    return (
                        <li key={enrollment.id}>
                            {student ? student.fullName : "Unknown student"} is enrolled in{" "}
                            {course ? course.title : "Unknown course"} — {enrollment.status} with {enrollment.grade}

                            {enrollment.status === "ACTIVE" && (
                                <>
                                    {" "}

                                    <select
                                        value={selectedGrades[enrollment.id] ?? ""}
                                        onChange={(e) =>
                                            setSelectedGrades((prev) => ({ ...prev, [enrollment.id]: e.target.value }))
                                        }
                                    >
                                        <option value="">-- Grade --</option>
                                        <option value="A">A</option>
                                        <option value="B">B</option>
                                        <option value="C">C</option>
                                        <option value="D">D</option>
                                        <option value="F">F</option>
                                    </select>

                                    <button onClick={() => handleDrop(enrollment.id)}>
                                        Drop
                                    </button>

                                    <button onClick={() => handleComplete(enrollment.id)}>
                                        Complete
                                    </button>
                                </>
                            )}
                        </li>
                    );
                })}
            </ul>
        </div>
    );
}

export default EnrollmentList;