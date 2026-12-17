package com.example.myAI200Java.serviceimpl;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.myAI200Java.entity.Student;
import com.example.myAI200Java.repository.StudentRepository;
import com.example.myAI200Java.service.EmbeddingService;
import com.example.myAI200Java.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    
    private final EmbeddingService embeddingService;

    public StudentServiceImpl(StudentRepository repository,EmbeddingService embeddingService) {
        this.repository = repository;
        this.embeddingService = embeddingService;
    }

    public Student save(Student student) {
    	
    List<Float> list = embeddingService.generateEmbedding(student.getDetails());
       student.setEmbeddingDetails(list);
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
    
    public List<Student> search(String text) {

        List<Float> queryEmbedding =
                embeddingService.generateEmbedding(text);

        return repository.searchByVector(queryEmbedding);
    }
}

