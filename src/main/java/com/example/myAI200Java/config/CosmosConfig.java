package com.example.myAI200Java.config;

import com.azure.cosmos.CosmosClient;
import com.azure.cosmos.CosmosClientBuilder;
import com.azure.cosmos.CosmosDatabase;
import com.azure.cosmos.CosmosContainer;
import com.azure.cosmos.models.CosmosContainerProperties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
public class CosmosConfig {
//
//	@Value("${cosmos.endpoint}")
//	private String endpoint;
//
//	@Value("${cosmos.key}")
//	private String key;
//
//	@Value("${cosmos.database}")
//	private String databaseName;
//
//	@Value("${cosmos.container}")
//	private String containerName;
//
//	@Bean(destroyMethod = "close")
//	public CosmosClient cosmosClient() {
//
//		return new CosmosClientBuilder().endpoint(endpoint).key(key).buildClient();
//	}
//
//	@Bean
//	public CosmosContainer cosmosContainer(CosmosClient client) {
//
//		// Create database if it does not exist
//		client.createDatabaseIfNotExists(databaseName);
//
//		// Get database reference
//		CosmosDatabase database = client.getDatabase(databaseName);
//
//		// Create container if it does not exist
//		database.createContainerIfNotExists(new CosmosContainerProperties(containerName, "/id"));
//
//		// Return container reference
//		return database.getContainer(containerName);
//	}
//
}
