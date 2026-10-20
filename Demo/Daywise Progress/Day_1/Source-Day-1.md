# Day 1 - Source and Implementation Progress

## Project

Student Task Management App

## Day 1 - Student Registration

### Goal

Allow a student to register an account with a unique email and securely stored password.

### Implemented

- `Student` entity maps student account data to the `students` database table.
- Student fields: `id`, `name`, `email`, and `password`.
- Email is required and unique in the database.
- `StudentRepository` provides database access and email lookup.
- `RegistrationForm` validates name, email format, and password length.
- Registration form trims names and emails; the service lowercases email addresses.
- `StudentService` checks for an existing email and saves a new student.
- Passwords are encoded with BCrypt before saving; the plain password is not stored.
- `AuthController` displays and processes the registration page at `/register`.
- The registration page displays validation errors, duplicate-email errors, and a success message.
- `PasswordConfig` provides the BCrypt password encoder.
- H2 remains the development database; no MySQL installation is required.

### Source files added or updated

- `pom.xml` - added the Spring Security crypto dependency for BCrypt.
- `src/main/java/com/Stundent/Management/App/Demo/config/PasswordConfig.java`
- `src/main/java/com/Stundent/Management/App/Demo/controller/AuthController.java`
- `src/main/java/com/Stundent/Management/App/Demo/dto/RegistrationForm.java`
- `src/main/java/com/Stundent/Management/App/Demo/entity/Student.java`
- `src/main/java/com/Stundent/Management/App/Demo/repository/StudentRepository.java`
- `src/main/java/com/Stundent/Management/App/Demo/service/EmailAlreadyRegisteredException.java`
- `src/main/java/com/Stundent/Management/App/Demo/service/StudentService.java`
- `src/main/resources/templates/auth/register.html`

### Not implemented yet

- Student login and logout.
- Task creation, task listing, and task-status updates.
- Task entity, task repository, task service, and task pages.

### Next day

Day 2: implement student login and logout using plain Spring MVC and `HttpSession`.
