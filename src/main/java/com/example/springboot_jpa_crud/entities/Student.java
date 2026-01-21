package com.example.springboot_jpa_crud.entities;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String name;

	public Student() {

	}

	public Student(int id, String name) {
		this.id = id;
		this.name = name;

	}

	public void setId(int id) {
		this.id = id;

	}

	public void setName(String name) {
		this.name = name;

	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}
}
