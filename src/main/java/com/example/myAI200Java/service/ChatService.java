package com.example.myAI200Java.service;


import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final OpenAIClient openAIClient;

    @Value("${azure.openai.deployment-name}")
    private String deploymentName;

    public ChatService(OpenAIClient openAIClient) {
        this.openAIClient = openAIClient;
    }

    public String chat(String message) {

//        ChatCompletionCreateParams params =
//                ChatCompletionCreateParams.builder()
//                        .addUserMessage(message)
//                        .model(deploymentName)
//                        .build();
    	
    	ChatCompletionCreateParams params =
    	        ChatCompletionCreateParams.builder()
    	                .model(deploymentName)
    	                .addSystemMessage(
    	                        "You are a Java trainer. " +
    	                        "Only answer questions related to Java technologies. " +
    	                        "If the user asks about React, Angular, Python, JavaScript, Azure, " +
    	                        "or any other technology that is not Java, " +
    	                        "reply exactly: I don't know."
    	                )
    	                .addUserMessage(message)
    	                .build();

        ChatCompletion response =
                openAIClient.chat()
                        .completions()
                        .create(params);

        return response.choices()
                .get(0)
                .message()
                .content()
                .orElse("");
    }
}
