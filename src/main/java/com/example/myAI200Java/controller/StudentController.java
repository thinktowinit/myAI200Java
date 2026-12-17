
package com.example.myAI200Java.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.myAI200Java.entity.Student;
import com.example.myAI200Java.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
    private StudentService service;

 

    @PostMapping
    public Student save(@RequestBody Student student) {
        return service.save(student);
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable String id) {
        return service.findById(id);
    }

    @GetMapping
    public List<Student> findAll() {
        return service.findAll();
    }

    @PutMapping("/{id}")
    public Student update(
            @PathVariable String id,
            @RequestBody Student student) {

        student.setId(id);
        return service.save(student);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {

        service.deleteById(id);
        return "Student deleted successfully";
    }
    
    @GetMapping("/search")
    public List<Student> search(@RequestParam String text) {
        return service.search(text);
    }
}
