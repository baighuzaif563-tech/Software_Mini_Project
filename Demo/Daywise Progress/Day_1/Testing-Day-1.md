# Day 1 - Testing Progress

## Day 1 - Student Registration

### Tests added

`src/test/java/com/Stundent/Management/App/Demo/StudentRegistrationTests.java`

- `registersStudentWithNormalizedEmailAndHashedPassword`
  - Checks email is trimmed and stored in lowercase.
  - Checks the saved password is not the plain password.
  - Checks BCrypt can verify the original password against the saved hash.
  - Checks the student was saved in the repository.
- `rejectsAnAlreadyRegisteredEmailRegardlessOfCase`
  - Checks registering the same email with different letter casing is rejected.
- `rejectsInvalidRegistrationFields`
  - Checks validation rejects a blank name, invalid email, and short password.

The existing `DemoApplicationTests.contextLoads` test checks that the Spring application context starts.

### Test result

- The user reported that the test run showed no failures.
- The assistant could not independently run the test command in this session because permission to run tests was denied.
- No detailed test-run summary was available to record the exact number of tests or elapsed time.

### Run tests

From the `Demo` project folder in PowerShell:

```powershell
.\mvnw.cmd test
```

### Day 2 testing to do

- Valid login succeeds.
- Invalid login is rejected.
- Logged-out visitors cannot access protected task pages.
- Logout ends the authenticated session.
