import { useState, useEffect } from "react";

type Course = {
    id: number;
    title: string;
    instructorName: string;
    credits: number;
    maxCapacity: number;
}

function CourseList(){
    const [courses, setCourses] = useState<Course[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string|null>(null);

    useEffect(() => {
        fetch("http://localhost:8081/course")
            .then((response) =>{
                if (!response.ok) {
                    throw new Error("Failed to fetch course");
                }
                return response.json();
            })
            .then((data) => {
                setCourses(data);
                setLoading(false);
            })
            .catch((err) => {
                setError(err.message);
                setLoading(false);
            });
    }, []);
    if(loading) return <p>Loading...</p>;
    if (error) return <p>Error: {error}</p>;

    return (
        <div>
            <h2>Course</h2>
            <ul>
                {courses.map((course) => (
                    <li key={course.id}>
                        {course.title} taught by {course.instructorName} which is {course.credits} and course has {course.maxCapacity} capacity
                    </li>
                ))}
            </ul>
        </div>
    );
}
export default CourseList;
