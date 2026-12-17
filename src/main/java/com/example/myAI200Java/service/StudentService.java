package com.example.myAI200Java.service;

import java.util.List;

import com.example.myAI200Java.entity.Student;

public interface StudentService {

	Student save(Student student);

	Student findById(String id);

	List<Student> findAll();

	void deleteById(String id);
	 public List<Student> search(String text);

}
