
package com.example.myAI200Java.service;

import com.openai.client.OpenAIClient;
import com.openai.models.embeddings.EmbeddingCreateParams;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmbeddingService {

    private final OpenAIClient client;
    private final String embeddingModel;

    public EmbeddingService(
            OpenAIClient client,
            @Value("${azure.openai.embedding-model}") String embeddingModel) {

        this.client = client;
        this.embeddingModel = embeddingModel;
    }

    public List<Float> generateEmbedding(String text) {

        EmbeddingCreateParams params =
                EmbeddingCreateParams.builder()
                        .model(embeddingModel)
                        .input(text)
                        .encodingFormat(
                                EmbeddingCreateParams.EncodingFormat.FLOAT)
                        .build();

        var response = client.embeddings().create(params);

        return response.data()
                .get(0)
                .embedding();
    }
}
