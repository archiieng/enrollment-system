# Enrollment System — Frontend

A React + TypeScript client for the [Enrollment System backend](../enrollment-system) — lets you view students and courses, enroll a student in a course, and complete or drop existing enrollments, all backed by the real API.

## Tech stack

- React
- TypeScript
- Vite
## Features

- **Student list** and **Course list** — fetched live from the backend
- **Enrollment list** — resolves raw student/course IDs into readable names
- **Enroll form** — pick a student and course from dropdowns, submits a real enrollment; surfaces backend validation errors (e.g. course full, duplicate enrollment) directly in the UI
- **Complete / Drop actions** — per-enrollment controls, including a grade selector for completing a course
## Running locally

1. Make sure the backend is running at `http://localhost:8081` (see the backend README).
2. Install dependencies and start the dev server:
```bash
   npm install
   npm run dev
```
3. Open the printed local URL (typically `http://localhost:5173`).
## Notes

- CORS is configured on the backend to allow requests from `http://localhost:5173`.
- All requests currently point at `http://localhost:8081` directly; if the backend port changes, update the `fetch` base URLs in the components under `src/components/`.
## Status

Core flow (view, enroll, complete with grade, drop) is complete and working end-to-end. Planned polish: loading states, drop confirmation, and displaying human-friendly student/course identifiers once added on the backend.
 