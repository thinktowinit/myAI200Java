package com.example.myAI200Java.service;

import java.util.List;

import com.example.myAI200Java.entity.Student;
import com.example.myAI200Java.entity.StudentEntity;

public interface StudentService {

//	Student save(Student student);
//
//	Student findById(String id);
//
//	List<Student> findAll();
//
//	void deleteById(String id);
//
//	public List<Student> search(String text);

	StudentEntity saveStudentEntity(StudentEntity student);

	StudentEntity findStudentEntityById(Long id);

	List<StudentEntity> findAllStudentEntitys();

	StudentEntity updateStudentEntity(Long id, StudentEntity student);

	void deleteStudentEntityById(Long id);
	
	public List<StudentEntity> searchStudentEntity(String text);

}
