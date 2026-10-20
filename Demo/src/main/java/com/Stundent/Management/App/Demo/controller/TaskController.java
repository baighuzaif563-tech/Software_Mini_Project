package com.Stundent.Management.App.Demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TaskController {

	@GetMapping("/tasks")
	public String showTasks(HttpSession session, Model model) {
		model.addAttribute("studentName", session.getAttribute("studentName"));
		return "tasks";
	}
}
