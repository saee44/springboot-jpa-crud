package com.example.springboot_jpa_crud.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot_jpa_crud.entities.Student;
import com.example.springboot_jpa_crud.services.StudentServices;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
	StudentServices studentservices;

	@GetMapping("/getstudents")
	public List<Student> getStudent() {
		return studentservices.getStudent();
	}
	
	@PostMapping("/addstudents")
	public Student addStudent(@RequestBody Student students) {
		return studentservices.addStudent(students);
	}
}
