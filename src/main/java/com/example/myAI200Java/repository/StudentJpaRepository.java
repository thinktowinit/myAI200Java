
package com.example.myAI200Java.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.myAI200Java.entity.StudentEntity;

@Repository
public interface StudentJpaRepository
        extends JpaRepository<StudentEntity, Long> {

}
