package com.example.myAI200Java.controller;


import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.myAI200Java.dto.ChatRecord;
import com.example.myAI200Java.service.ChatHistoryService;
import com.example.myAI200Java.service.ChatService;

@RestController
public class ChatController {

    private final ChatService chatService;
    private final ChatHistoryService chatHistoryService;

    public ChatController(
            ChatService chatService,
            ChatHistoryService chatHistoryService) {

        this.chatService = chatService;
        this.chatHistoryService = chatHistoryService;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {

        return chatService.chat(message);
    }
    
    @GetMapping("/chat/history")
    public List<ChatRecord> getHistory() throws IOException {
        return chatHistoryService.getHistory();
    }
}
