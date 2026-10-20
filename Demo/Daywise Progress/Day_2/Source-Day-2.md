# Day 2 - Source and Implementation Progress

## Project

Student Task Management System

## Day 2 - Login, Logout, and Page Protection

### Goal

Allow registered students to log in, keep their identity in an HTTP session, and restrict access to the temporary tasks page to logged-in students.

### Implemented

- Added the root route `/` to redirect to `/login`.
- Added the login page and POST handler. Login trims and lowercases email, looks up the student, and checks the submitted password against the stored password hash using the existing `PasswordEncoder`.
- Login failures show the same message for an unknown email or incorrect password.
- Successful login stores `studentId` and `studentName` in `HttpSession` and redirects to `/tasks`.
- Added POST `/logout`, which invalidates the session and redirects to `/login?logout`.
- Successful registration now redirects to login with the flash message: “Registration successful. Please log in.”
- Added an MVC interceptor that redirects requests to `/tasks` and `/tasks/**` to login when the session has no `studentId`.
- Added a temporary tasks page with the student's name, a Day 3 placeholder, and a POST logout form.
- Styled the login and registration pages consistently.
- Confirmed `StudentRepository.findByEmail` was already present and did not need changes.
- Added the Spring Boot H2 console module to the Maven dependencies after the configured console route returned 404. The project POM currently specifies Spring Boot 4.1.1.

### Source files added or updated

- `pom.xml` - added `spring-boot-h2console`.
- `src/main/java/com/Stundent/Management/App/Demo/controller/AuthController.java`
- `src/main/java/com/Stundent/Management/App/Demo/config/WebConfig.java`
- `src/main/java/com/Stundent/Management/App/Demo/controller/TaskController.java`
- `src/main/resources/templates/auth/login.html`
- `src/main/resources/templates/auth/register.html`
- `src/main/resources/templates/tasks.html`

### Not implemented yet

- Task entity, task persistence, creation, listing, or status updates.
- Persistent database storage; the current H2 database is in memory and is cleared when the app stops.

### Next day

Day 3: add task creation and listing for the logged-in student.
