import { useState, useEffect } from "react";

type Student = {
    id: number;
    fullName: string;
    email: string;
    groupName: string;
};



function StudentList() {
    const [students, setStudents] = useState<Student[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        fetch("http://localhost:8081/student")
            .then((response) => {
                if (!response.ok) {
                    throw new Error("Failed to fetch students");
                }
                return response.json();
            })
            .then((data) => {
                setStudents(data);
                setLoading(false);
            })
            .catch((err) => {
                setError(err.message);
                setLoading(false);
            });
    }, []);

    if (loading) return <p>Loading students...</p>;
    if (error) return <p>Error: {error}</p>;

    return (
        <div>
            <h3>Students</h3>
            <ul>
                {students.map((student) => (
                    <li key={student.id}>
                        {student.fullName} — {student.email} is enrolled ({student.groupName})
                    </li>
                ))}
            </ul>
        </div>
    );
}

export default StudentList;