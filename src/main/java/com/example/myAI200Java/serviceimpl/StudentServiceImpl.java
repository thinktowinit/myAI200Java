package com.example.myAI200Java.serviceimpl;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.myAI200Java.entity.Student;
import com.example.myAI200Java.repository.StudentRepository;
import com.example.myAI200Java.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public Student findById(String id) {
        return repository.findById(id);
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}

