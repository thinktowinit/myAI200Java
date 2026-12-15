package com.example.myAI200Java.dto;



import java.time.Instant;

public class ChatRecord {

    private Instant timestamp;
    private String userMessage;
    private String assistantResponse;

    public ChatRecord() {
    }

    public ChatRecord(Instant timestamp, String userMessage,
                      String assistantResponse) {
        this.timestamp = timestamp;
        this.userMessage = userMessage;
        this.assistantResponse = assistantResponse;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getUserMessage() {
        return userMessage;
    }

    public void setUserMessage(String userMessage) {
        this.userMessage = userMessage;
    }

    public String getAssistantResponse() {
        return assistantResponse;
    }

    public void setAssistantResponse(String assistantResponse) {
        this.assistantResponse = assistantResponse;
    }
}

