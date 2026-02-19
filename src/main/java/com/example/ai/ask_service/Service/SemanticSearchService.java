package com.example.ai.ask_service.Service;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SemanticSearchService {
    private final EmbeddingModel embeddingModel;
    private final List<String>documents=new ArrayList<>();
    private final List<float[]>documentVectors=new ArrayList<>();
    public SemanticSearchService(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    @PostConstruct
    public void init(){
        documents.add("Spring Boot makes Java development easier");
        documents.add("Microservices architecture is scalable");
        documents.add("JWT is used for authentication");
        documents.add("Pizza is my favorite food");
        documents.add("Hibernate is an ORM framework");

        for(String doc :documents){
            float[] vector=embeddingModel.embed(doc);
            documentVectors.add(vector);
        }
    }
    public String search(String query){
        float[] queryVector= embeddingModel.embed(query);
        double similarity=-1;
        int bestIndex=-1;


    }
}
