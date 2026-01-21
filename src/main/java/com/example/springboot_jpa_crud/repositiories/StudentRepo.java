package com.example.springboot_jpa_crud.repositiories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springboot_jpa_crud.entities.Student;

public interface StudentRepo extends JpaRepository<Student,Integer>{

}
