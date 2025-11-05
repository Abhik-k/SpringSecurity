package com.springsecurity.teluskoLearning.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springsecurity.teluskoLearning.entity.Student;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	private List<Student> students = new ArrayList<>(List.of
			(new Student(1,"Abhishek",74),
			(new Student(2,"Navin",92))));
	
	@GetMapping()
	public List<Student> getAllStudent(){
		return students;
	}
	
	@GetMapping("/session")
	public String getSessionID(HttpServletRequest request) {
		return "Session ID - "+request.getSession().getId();
	}
	
	@PostMapping()
	public Student addStudent(@RequestBody Student student) {
		students.add(student);
		return student;
	}
	
	@GetMapping("/csrf")
	public CsrfToken getCsrfToken(HttpServletRequest request) {
		return (CsrfToken)request.getAttribute("_csrf");
	}
}
