import StudentList from "./components/StudentList";
import CourseList from "./components/CourseList.tsx";
import EnrollmentList from "./components/EnrollmentList.tsx";
import EnrollForm from "./components/EnrollForm.tsx";
import "./App.css"

function App() {
  return (
      <div className="app">
          <header className="App-header">
              <h1>Enrollment System</h1>
          </header>
          <main className="app-main">
              <section className="card">
                  <EnrollForm />
              </section>
              <section className="card">
                  <EnrollmentList />
              </section>

              <div className="two-column">
                  <section className="card">
                      <StudentList />
                  </section>
                  <section className="card">
                      <CourseList />
                  </section>
              </div>
          </main>
      </div>
  );
}

export default App;