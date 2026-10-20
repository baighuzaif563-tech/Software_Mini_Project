package com.Stundent.Management.App.Demo.controller;

import com.Stundent.Management.App.Demo.dto.RegistrationForm;
import com.Stundent.Management.App.Demo.entity.Student;
import com.Stundent.Management.App.Demo.repository.StudentRepository;
import com.Stundent.Management.App.Demo.service.EmailAlreadyRegisteredException;
import com.Stundent.Management.App.Demo.service.StudentService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.Locale;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

	private final StudentService studentService;
	private final StudentRepository studentRepository;
	private final PasswordEncoder passwordEncoder;

	public AuthController(
			StudentService studentService,
			StudentRepository studentRepository,
			PasswordEncoder passwordEncoder) {
		this.studentService = studentService;
		this.studentRepository = studentRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@GetMapping("/")
	public String home() {
		return "redirect:/login";
	}

	@GetMapping("/login")
	public String showLoginForm() {
		return "auth/login";
	}

	@PostMapping("/login")
	public String login(
			@RequestParam("email") String email,
			@RequestParam("password") String password,
			HttpSession session,
			Model model) {
		String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
		Student student = studentRepository.findByEmail(normalizedEmail).orElse(null);

		if (student == null || !passwordEncoder.matches(password, student.getPassword())) {
			model.addAttribute("errorMessage", "Invalid email or password");
			return "auth/login";
		}

		session.setAttribute("studentId", student.getId());
		session.setAttribute("studentName", student.getName());
		return "redirect:/tasks";
	}

	@PostMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login?logout";
	}

	@GetMapping("/register")
	public String showRegistrationForm(Model model) {
		model.addAttribute("registrationForm", new RegistrationForm());
		return "auth/register";
	}

	@PostMapping("/register")
	public String register(
			@Valid @ModelAttribute("registrationForm") RegistrationForm registrationForm,
			BindingResult bindingResult,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			return "auth/register";
		}

		try {
			studentService.register(registrationForm);
		} catch (EmailAlreadyRegisteredException exception) {
			bindingResult.rejectValue("email", "email.duplicate", exception.getMessage());
			return "auth/register";
		}

		redirectAttributes.addFlashAttribute("successMessage", "Registration successful. Please log in.");
		return "redirect:/login";
	}
}
