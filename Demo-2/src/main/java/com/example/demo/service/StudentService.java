package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	StudentRepository repo;
	
	public Student saveStudent1(Student s) {
        return repo.save(s);
    }
	public List<Student> getStudents() {
        return repo.findAll();
    }
	public Student saveStudent(Student s) {
		return null;
	}
}
