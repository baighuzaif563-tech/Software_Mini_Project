# Day 2 Evidence

| File | What it proves | Related test |
|---|---|---|
| D2_02a_Name_Blank_Form_Before_Submit.png | Form with name left blank (message not shown yet) | AUTH-02 (incomplete) |
| D2_02_Registration_Validation.png | Blank email is blocked with "Please fill out this field" (browser message) | AUTH-03 |
| D2_02c_Password_5_Chars_Rejected.png | 5-character password rejected (minimum is 8) | Password length check |
| D2_02d_Password_6_Chars_Rejected.png | 6-character password rejected (minimum is 8) | Password length check |
| D2_02b_Name_Required_Message.png | Blank name blocked with "Please fill out this field" (browser message; retake from a fresh page recommended) | AUTH-02 |
| D2_02e_Password_7_Chars_Rejected.png | 7-character password rejected (minimum is 8) | AUTH-10 |
| D2_02f_Invalid_Email_Rejected.png | Email 'abc' rejected (browser message) | AUTH-12 |
| D2_03d_Duplicate_Email_Uppercase.png | Same email in UPPER CASE rejected as already registered | AUTH-13 |
| D2_07a_Login_Page_Address_Bar_PARTIAL.png | Login page at localhost:8080/login. Does NOT yet prove /tasks was blocked, retake | AUTH-09 (incomplete) |
| D2_03a_H2_Empty_Before_Registration.png | STUDENTS table empty before registering | AUTH-01 (before) |
| D2_03_Registration_Success.png | Registration success message (1st account) | AUTH-01 |
| D2_03b_Duplicate_Email.png | Same email rejected: message says account is already registered | AUTH-04 |
| D2_03c_Registration_Success_2nd_Account.png | Registration success message (2nd account) | AUTH-01 |
| D2_04_Database_Student_Record.png | Student row saved in H2 | AUTH-01 |
| D2_04b_Password_Hash.png | Stored password starts with $2a$10$ (BCrypt hash) | AUTH-15 |
| D2_05_Login_Success.png / D2_05e_...2nd_Account.png | Valid login opens welcome page | AUTH-05 |
| D2_05b_Logout.png / D2_05d_...2nd_Account.png | Logout returns to login with message | AUTH-08 |
| D2_05c_Login_Empty_Field_Check.png | Empty email blocked on login form | Extra check |
| D2_06_Invalid_Login.png | Wrong credentials show a safe message | AUTH-06 or AUTH-07 |
| D2_08_JUnit_Results.png | 3 JUnit tests passed | UT-02, UT-03, UT-04 |

## Still to add
- D2_01_Registration_Form.png (empty form)
- AUTH-02 message screenshot (blank name, click Register, show the message)
- D2_07_Logout_Protected_Page.png (AUTH-09)
- Password 7 chars rejected and 8 chars accepted (AUTH-10, AUTH-11)
- Invalid email format, upper-case duplicate, spaces-only name (AUTH-12, 13, 14)
- D2_09_App_Started.png, UT-01 result
- Jira board, Jira comment, GitHub push screenshots
- Retake D2_08_JUnit_Results.png wider
