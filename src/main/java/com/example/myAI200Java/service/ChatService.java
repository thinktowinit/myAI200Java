
package com.example.myAI200Java.service;

import java.io.IOException;
import java.time.Instant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.myAI200Java.dto.ChatRecord;
import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

@Service
public class ChatService {

    private final OpenAIClient openAIClient;
    private final String deploymentName;
    private final ChatHistoryService chatHistoryService;

    public ChatService(
            OpenAIClient openAIClient,
            ChatHistoryService chatHistoryService,
            @Value("${azure.openai.deployment-name}") String deploymentName) {

        this.openAIClient = openAIClient;
        this.chatHistoryService = chatHistoryService;
        this.deploymentName = deploymentName;
    }

    public String chat(String message) {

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

        String assistantResponse = response.choices()
                .get(0)
                .message()
                .content()
                .orElse("");

        // Create chat record
        ChatRecord record = new ChatRecord(
                Instant.now(),
                message,
                assistantResponse
        );

        // Save chat record to JSON file
        try {
            chatHistoryService.saveHistory(record);
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to save chat history", e
            );
        }

        return assistantResponse;
    }
}
