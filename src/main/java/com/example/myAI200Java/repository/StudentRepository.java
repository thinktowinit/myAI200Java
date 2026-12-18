package com.example.myAI200Java.repository;



import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.azure.cosmos.CosmosContainer;
import com.azure.cosmos.models.CosmosQueryRequestOptions;
import com.azure.cosmos.models.PartitionKey;
import com.azure.cosmos.models.SqlParameter;
import com.azure.cosmos.models.SqlQuerySpec;
import com.example.myAI200Java.entity.Student;

//@Repository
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
    
 // Semantic search using embeddings
    public List<Student> searchByVector(List<Float> queryEmbedding) {

        // Convert Float list to Double list for Cosmos DB parameter
        List<Double> vector = new ArrayList<>();

        for (Float value : queryEmbedding) {
            vector.add(value.doubleValue());
        }

//        String sql = """
//                SELECT TOP 5 *
//                FROM c
//                ORDER BY VectorDistance(c.embeddingDetails, @embedding)
//                """;
        
        String sql = """
        	    SELECT TOP 10
        	        c.id,
        	        c.name,
        	        c.details,
        	        VectorDistance(c.embeddingDetails, @embedding) AS score
        	    FROM c
        	    ORDER BY VectorDistance(c.embeddingDetails, @embedding)
        	    """;

        SqlQuerySpec querySpec = new SqlQuerySpec(
                sql,
                List.of(new SqlParameter("@embedding", vector))
        );

        return container.queryItems(
                querySpec,
                new CosmosQueryRequestOptions(),
                Student.class
        ).stream().toList();
    }
}

