package com.example.springboot_jpa_crud.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springboot_jpa_crud.entities.Student;
import com.example.springboot_jpa_crud.repositiories.StudentRepo;

@Service
public class StudentServices {
	
	@Autowired
	StudentRepo studentrepo;
	
		public List<Student> getStudent() {
			return studentrepo.findAll();
		}
		
		public Student addStudent(Student student) {
			return studentrepo.save(student);
		}
}
