
package com.example.myAI200Java.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.myAI200Java.entity.StudentEntity;
import com.example.myAI200Java.repository.StudentJpaRepository;
import com.example.myAI200Java.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentJpaRepository studentJpaRepository;

    public StudentServiceImpl(
            StudentJpaRepository studentJpaRepository) {
        this.studentJpaRepository = studentJpaRepository;
    }

    @Override
    public StudentEntity saveStudentEntity(StudentEntity student) {
        return studentJpaRepository.save(student);
    }

    @Override
    public StudentEntity findStudentEntityById(Long id) {
        return studentJpaRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Student not found: " + id));
    }

    @Override
    public List<StudentEntity> findAllStudentEntitys() {
        return studentJpaRepository.findAll();
    }

    @Override
    public StudentEntity updateStudentEntity(Long id, StudentEntity student) {

        StudentEntity existing = findStudentEntityById(id);

        existing.setRegisterId(student.getRegisterId());
        existing.setName(student.getName());
        existing.setCourse(student.getCourse());
        existing.setEmail(student.getEmail());
        existing.setDetails(student.getDetails());

        return studentJpaRepository.save(existing);
    }

    @Override
    public void deleteStudentEntityById(Long id) {
        studentJpaRepository.deleteById(id);
    }

    @Override
    public List<StudentEntity> searchStudentEntity(String text) {
        return studentJpaRepository.findAll();
    }
}
