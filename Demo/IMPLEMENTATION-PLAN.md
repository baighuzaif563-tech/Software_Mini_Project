# Student Task Management - Four-Day Implementation Plan

## Project scope

Build two modules:

1. **Student authentication:** register, log in, and log out.
2. **Task management:** create and view tasks, then update task status.

Each task belongs to the student who created it. A student must never see or change another student's tasks.

## Main entities

### `Student`

- `id` - primary key
- `name` - student's name
- `email` - required and unique; normalize to lowercase
- `password` - BCrypt hash only; never store the plain password

### `Task`

- `id` - primary key
- `title` - required
- `description` - optional
- `status` - `TODO`, `IN_PROGRESS`, or `DONE`
- `createdAt` - creation time
- `student` - many tasks belong to one student

No separate `User` entity is needed for this basic app: `Student` is the account. No role entity is needed because all accounts have the same student role.

## Suggested source structure

Add these packages under the existing base package, `com.Stundent.Management.App.Demo`:

```text
src/main/java/com/Stundent/Management/App/Demo/
├── DemoApplication.java
├── config/
│   └── SecurityConfig.java
├── controller/
│   ├── AuthController.java
│   └── TaskController.java
├── dto/
│   ├── RegistrationForm.java
│   └── TaskForm.java
├── entity/
│   ├── Student.java
│   ├── Task.java
│   └── TaskStatus.java
├── repository/
│   ├── StudentRepository.java
│   └── TaskRepository.java
└── service/
    ├── StudentService.java
    ├── StudentUserDetailsService.java
    └── TaskService.java
src/main/resources/
├── application.properties
└── templates/
    ├── auth/
    │   ├── login.html
    │   └── register.html
    └── tasks/
        ├── list.html
        └── form.html
src/test/java/com/Stundent/Management/App/Demo/
├── StudentServiceTests.java
├── AuthControllerTests.java
└── TaskControllerTests.java
```

## What each layer does

- **Entity:** maps `Student` and `Task` to database tables.
- **Repository:** database operations; task queries must filter by student.
- **Service:** registration, password hashing, and task ownership/business rules.
- **Controller:** receives web requests and returns Thymeleaf pages.
- **DTO/form:** accepts and validates page input; do not bind passwords directly to the entity.
- **Security config:** protects pages, configures login/logout, and provides BCrypt password encoding.
- **Templates:** registration, login, task list, and task form pages.

## Day 1 - Student entity and registration

**Implementation status:** Registration code and focused tests have been added. The tests still need to be run.

- Create the `Student` entity and `StudentRepository`.
- Add a registration form DTO with validation for name, email, and password.
- Implement registration in `StudentService`.
- Normalize email and check that it is not already registered.
- Hash passwords with BCrypt before saving.
- Build the registration page and show validation/duplicate-email errors.
- Test successful registration, invalid input, duplicate email, and that passwords are stored hashed.

**GitHub push**

```bash
git add pom.xml src
git commit -m "Add student registration"
git push
```

## Day 2 - Login and logout

- Add the Spring Security dependency.
- Configure a `StudentUserDetailsService` to find students by email.
- Configure `SecurityConfig` with the login page, BCrypt, and logout.
- Build the login page and show a clear message for failed login.
- Protect the task pages so logged-out visitors cannot access them.
- Test valid login, invalid login, protected pages, and logout.

**GitHub push**

```bash
git add pom.xml src
git commit -m "Add student login and logout"
git push
```

## Day 3 - Create and view tasks

- Create `Task`, `TaskStatus`, and `TaskRepository`.
- Link each task to its owning student.
- Add task form validation and `TaskService` methods to create and list tasks.
- Build the task form and task list pages.
- List only the logged-in student's tasks.
- Test creating and viewing tasks, including that students cannot see each other's tasks.

**GitHub push**

```bash
git add src
git commit -m "Add task creation and listing"
git push
```

## Day 4 - Update status, verify, and finish

- Add a status control on each task and allow only `TODO`, `IN_PROGRESS`, or `DONE`.
- Check ownership in the service before changing a task.
- Test status updates, invalid statuses, and attempts to change another student's task.
- Run the full test suite and fix issues.
- Confirm registration, login/logout, task creation/listing, and status updates work together.
- Review the README or project instructions and document how to run the app.

**GitHub push**

```bash
git add src README.md
git commit -m "Add task status updates and finish MVP"
git push
```

## Database note

The project currently uses `jdbc:h2:mem:studentdb`. This is fine for testing, but its data is cleared when the app stops. If you want student accounts and tasks to remain after restarting the app, configure H2 to use a file-backed database before relying on it for saved data. MySQL is not required for this plan.

## Before the first push

- Make sure this project folder is inside the Git repository you intend to use.
- Make sure that repository has a GitHub remote named `origin` and a branch set up.
- If `git push` reports that no upstream branch exists, use `git push -u origin <your-branch>` once, then use `git push` on later days.
