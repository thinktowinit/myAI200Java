
package com.example.myAI200Java.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.myAI200Java.dto.ChatRecord;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ChatHistoryService {

    private final ObjectMapper objectMapper;
    private final Path directory;

    public ChatHistoryService(
            ObjectMapper objectMapper,
            @Value("${chat.history.path:/home/chat_history}")
            String directoryPath) {

        this.objectMapper = objectMapper;
        this.directory = Paths.get(directoryPath);
    }

    // Save one chat record in a separate JSON file
    public void saveHistory(ChatRecord record) throws IOException {

        Files.createDirectories(directory);

        String filename = "chat_"
                + record.getTimestamp().toEpochMilli()
                + "_" + UUID.randomUUID()
                + ".json";

        Path filePath = directory.resolve(filename);

        String jsonData = objectMapper
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(record);

        Files.writeString(filePath, jsonData);
    }

    // Retrieve all chat records
    public List<ChatRecord> getHistory() throws IOException {

        if (!Files.exists(directory)) {
            return List.of();
        }

        try (Stream<Path> files = Files.list(directory)) {

            return files
                    .filter(path -> path.getFileName()
                            .toString().endsWith(".json"))
                    .sorted(Comparator.comparing(Path::getFileName))
                    .map(this::readRecord)
                    .toList();
        }
    }

    private ChatRecord readRecord(Path filePath) {

        try {
            return objectMapper.readValue(
                    filePath.toFile(),
                    ChatRecord.class
            );
        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to read chat history: " + filePath, e
            );
        }
    }
}
