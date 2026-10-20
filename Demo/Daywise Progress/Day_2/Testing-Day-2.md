# Day 2 - Testing Progress

## Day 2 - Login, Logout, and Page Protection

### Manual checks

The user reported that the application and H2 console were running successfully. During troubleshooting:

- Opened the H2 console at `/h2-console` and connected to `jdbc:h2:mem:studentdb`.
- Confirmed the `STUDENTS` table was present. A query initially showed zero rows; that was before the user later confirmed the app flow was running successfully.
- Explained how to verify student records with `SELECT ID, NAME, EMAIL FROM STUDENTS;`.

The H2 console initially showed a 404 because the console module was not included. After adding the Spring Boot H2 console dependency and restarting the app, the console page opened. The first connection attempt used the console's default `C:/Users/Huzaif/test` URL and failed; using `jdbc:h2:mem:studentdb` connected to the application's in-memory database.

### Automated tests

- Existing test files were left unchanged.
- The user reported the existing tests were passing previously.
- The Day 2 Maven test suite was not run in this session.

### Run tests

From the `Demo` project folder in PowerShell:

```powershell
.\mvnw.cmd test
```

### Day 2 testing to do

- Verify invalid credentials show the same message for an unknown email and an incorrect password.
- Verify a direct request to `/tasks` without a session redirects to `/login`.
- Verify logout invalidates the session and a subsequent `/tasks` request redirects to login.
