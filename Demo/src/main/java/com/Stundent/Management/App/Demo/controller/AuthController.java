package com.Stundent.Management.App.Demo.controller;

import com.Stundent.Management.App.Demo.dto.RegistrationForm;
import com.Stundent.Management.App.Demo.service.EmailAlreadyRegisteredException;
import com.Stundent.Management.App.Demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

	private final StudentService studentService;

	public AuthController(StudentService studentService) {
		this.studentService = studentService;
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
			Model model) {
		if (bindingResult.hasErrors()) {
			return "auth/register";
		}

		try {
			studentService.register(registrationForm);
		} catch (EmailAlreadyRegisteredException exception) {
			bindingResult.rejectValue("email", "email.duplicate", exception.getMessage());
			return "auth/register";
		}

		model.addAttribute("registrationSuccess", true);
		model.addAttribute("registrationForm", new RegistrationForm());
		return "auth/register";
	}
}
