
package com.example.myAI200Java.config;

import com.azure.identity.AuthenticationUtil;
import com.azure.identity.DefaultAzureCredential;
import com.azure.identity.DefaultAzureCredentialBuilder;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.credential.BearerTokenCredential;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAIConfig {

    @Bean
    public OpenAIClient openAIClient(
            @Value("${azure.openai.endpoint}") String endpoint) {

    	DefaultAzureCredential credential =
    	        new DefaultAzureCredentialBuilder().build();

    	return OpenAIOkHttpClient.builder()
    	        .baseUrl(endpoint)
    	        .credential(
    	                BearerTokenCredential.create(
    	                        AuthenticationUtil.getBearerTokenSupplier(
    	                                credential,
    	                                "https://cognitiveservices.azure.com/.default"
    	                        )
    	                )
    	        )
    	        .build();
    }
}
