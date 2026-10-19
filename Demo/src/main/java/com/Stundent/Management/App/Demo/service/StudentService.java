package com.Stundent.Management.App.Demo.service;

import com.Stundent.Management.App.Demo.dto.RegistrationForm;
import com.Stundent.Management.App.Demo.entity.Student;
import com.Stundent.Management.App.Demo.repository.StudentRepository;
import java.util.Locale;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

	private final StudentRepository studentRepository;
	private final PasswordEncoder passwordEncoder;

	public StudentService(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
		this.studentRepository = studentRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public Student register(RegistrationForm form) {
		String normalizedEmail = form.getEmail().trim().toLowerCase(Locale.ROOT);
		if (studentRepository.existsByEmail(normalizedEmail)) {
			throw new EmailAlreadyRegisteredException(normalizedEmail);
		}

		Student student = new Student(
				form.getName().trim(),
				normalizedEmail,
				passwordEncoder.encode(form.getPassword()));
		return studentRepository.save(student);
	}
}
