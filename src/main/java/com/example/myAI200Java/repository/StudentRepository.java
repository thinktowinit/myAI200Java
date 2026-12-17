package com.example.myAI200Java.repository;



import java.util.List;

import org.springframework.stereotype.Repository;

import com.azure.cosmos.CosmosContainer;
import com.azure.cosmos.models.PartitionKey;
import com.example.myAI200Java.entity.Student;
import com.azure.cosmos.models.CosmosQueryRequestOptions;

@Repository
public class StudentRepository {

    private final CosmosContainer container;

    public StudentRepository(CosmosContainer container) {
        this.container = container;
    }

    // Insert or update
    public Student save(Student student) {

        return container.upsertItem(student).getItem();
    }

    // Find by ID
    public Student findById(String id) {

        return container.readItem(
                id,
                new PartitionKey(id),
                Student.class
        ).getItem();
    }

    // Get all students



// Get all students
public List<Student> findAll() {

    return container.queryItems(
            "SELECT * FROM c",
            new CosmosQueryRequestOptions(),
            Student.class
    ).stream().toList();
}


    // Delete by ID
    public void deleteById(String id) {

        container.deleteItem(
                id,
                new PartitionKey(id),
                null
        );
    }
}

