package com.example.ai.ask_service.Service;

import com.example.ai.ask_service.Repository.DocumentChunkRepository;
import com.example.ai.ask_service.model.DocumentChunk;
import com.example.ai.ask_service.util.TextChunker;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    private final EmbeddingModel embeddingModel;
    private final DocumentChunkRepository repository;

    public DocumentService(EmbeddingModel embeddingModel,
                           DocumentChunkRepository repository) {
        this.embeddingModel = embeddingModel;
        this.repository = repository;
    }

    public void processDocument(String text, String documentName) {

        List<String> chunks = TextChunker.chunkText(text, 1000, 200);

        int index = 0;

        for (String chunk : chunks) {

            float[] vector = embeddingModel.embed(chunk);

            String vectorString = vectorToString(vector);

            repository.insertChunk(
                    documentName,
                    index++,
                    chunk,
                    vectorString
            );
        }
    }

    private String vectorToString(float[] vector) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < vector.length; i++) {
            sb.append(vector[i]);
            if (i < vector.length - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }
}

