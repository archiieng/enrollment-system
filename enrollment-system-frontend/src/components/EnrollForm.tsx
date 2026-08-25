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

function getLocalDateString(): string {
    const now = new Date();
    const year = now.getFullYear();
    const month = String(now.getMonth() + 1).padStart(2, "0");
    const day = String(now.getDate()).padStart(2, "0");
    return `${year}-${month}-${day}`;
}

function EnrollForm() {
    const [students, setStudents] = useState<Student[]>([]);
    const [courses, setCourses] = useState<Course[]>([]);

    const [selectedStudentId, setSelectedStudentId] = useState("");
    const [selectedCourseId, setSelectedCourseId] = useState("");

    const [submitError, setSubmitError] = useState<string | null>(null);
    const [submitSuccess, setSubmitSuccess] = useState(false);

    useEffect(() => {
        fetch("http://localhost:8081/student")
            .then((res) => res.json())
            .then(setStudents);

        fetch("http://localhost:8081/course")
            .then((res) => res.json())
            .then(setCourses);
    }, []);

    function handleSubmit(e: React.FormEvent) {
        e.preventDefault();
        setSubmitError(null);
        setSubmitSuccess(false);

        fetch("http://localhost:8081/enrollment", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                studentId: Number(selectedStudentId),
                courseId: Number(selectedCourseId),
                enrollmentDate: getLocalDateString(),
            }),
        })
            .then(async (response) => {
                if (!response.ok) {
                    const errorBody = await response.text();

                    console.log("Status:", response.status);
                    console.log("Backend response:", errorBody);

                    throw new Error(errorBody || "Enrollment failed");
                }

                return response.json();
            })
            .then(() => {
                setSubmitSuccess(true);
                setSelectedStudentId("");
                setSelectedCourseId("");
            })
            .catch((err) => {
                setSubmitError(err.message);
            });
    }

    return (
        <div>
            <h3>Enroll a Student</h3>
            <form onSubmit={handleSubmit}>
                <select
                    value={selectedStudentId}
                    onChange={(e) => setSelectedStudentId(e.target.value)}
                    required
                >
                    <option value="">-- Select student --</option>
                    {students.map((s) => (
                        <option key={s.id} value={s.id}>
                            {s.fullName}
                        </option>
                    ))}
                </select>

                <select
                    value={selectedCourseId}
                    onChange={(e) => setSelectedCourseId(e.target.value)}
                    required
                >
                    <option value="">-- Select course --</option>
                    {courses.map((c) => (
                        <option key={c.id} value={c.id}>
                            {c.title}
                        </option>
                    ))}
                </select>

                <button type="submit">Enroll</button>
            </form>

            {submitError && <p style={{ color: "red" }}>{submitError}</p>}
            {submitSuccess && <p style={{ color: "green" }}>Enrolled successfully!</p>}
        </div>
    );
}

export default EnrollForm;