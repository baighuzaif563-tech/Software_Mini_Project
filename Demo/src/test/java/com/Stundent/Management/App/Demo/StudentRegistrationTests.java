package com.Stundent.Management.App.Demo;

import com.Stundent.Management.App.Demo.dto.RegistrationForm;
import com.Stundent.Management.App.Demo.entity.Student;
import com.Stundent.Management.App.Demo.repository.StudentRepository;
import com.Stundent.Management.App.Demo.service.EmailAlreadyRegisteredException;
import com.Stundent.Management.App.Demo.service.StudentService;
import java.util.Locale;
import java.util.UUID;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
class StudentRegistrationTests {

	@Autowired
	private StudentService studentService;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Test
	void registersStudentWithNormalizedEmailAndHashedPassword() {
		String email = "Student-" + UUID.randomUUID() + "@example.com";
		RegistrationForm form = registrationForm("Test Student", "  " + email + "  ", "safePassword123");

		Student savedStudent = studentService.register(form);

		assertEquals(email.toLowerCase(Locale.ROOT), savedStudent.getEmail());
		assertNotEquals("safePassword123", savedStudent.getPassword());
		assertTrue(passwordEncoder.matches("safePassword123", savedStudent.getPassword()));
		assertTrue(studentRepository.existsByEmail(savedStudent.getEmail()));
	}

	@Test
	void rejectsAnAlreadyRegisteredEmailRegardlessOfCase() {
		String email = "duplicate-" + UUID.randomUUID() + "@example.com";
		studentService.register(registrationForm("First Student", email, "safePassword123"));

		RegistrationForm duplicate = registrationForm("Second Student", email.toUpperCase(Locale.ROOT), "otherPassword123");

		assertThrows(EmailAlreadyRegisteredException.class, () -> studentService.register(duplicate));
	}

	@Test
	void rejectsInvalidRegistrationFields() {
		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
			Validator validator = factory.getValidator();
			RegistrationForm form = registrationForm("", "not-an-email", "short");

			assertTrue(validator.validate(form).size() >= 3);
		}
	}

	private RegistrationForm registrationForm(String name, String email, String password) {
		RegistrationForm form = new RegistrationForm();
		form.setName(name);
		form.setEmail(email);
		form.setPassword(password);
		return form;
	}
}
