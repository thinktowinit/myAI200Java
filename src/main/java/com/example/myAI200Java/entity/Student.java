package com.example.myAI200Java.entity;




import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;


public class Student {

    @JsonProperty("id")
    private String id;
    
    private String registerId;

    private String name;

    private String course;

    private String email;
    
    private String details;
    
    private List<Float> embeddingDetails;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRegisterId() {
		return registerId;
	}

	public void setRegisterId(String registerId) {
		this.registerId = registerId;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public List<Float> getEmbeddingDetails() {
		return embeddingDetails;
	}

	public void setEmbeddingDetails(List<Float> embeddingDetails) {
		this.embeddingDetails = embeddingDetails;
	}

	
    
    
}

