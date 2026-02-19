package com.example.ai.ask_service.Service;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.embedding.EmbeddingModel;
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

    /**
     * Manually populating document for demo use
     */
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

    /**
     * Search function which searches for closest match provided in request with closest match in database here document
     */
    public String search(String query){
        float[] queryVector= embeddingModel.embed(query);
        double bestScore=-1;
        int bestIndex=-1;

        for(int i=0;i<documentVectors.size();i++){
            double similarity=cosineSimilarity(queryVector,documentVectors.get(i));
            if (similarity>bestScore){
                bestScore=similarity;
                bestIndex=i;
            }
        }
        return """
                Query: %s
                Best Match: %s
                Similarity Score: %.4f
                """.formatted(query,documents.get(bestIndex),bestScore);
    }
    /**
     * cosine similarity function where two vectors are compared and compared on the basis of directiopn, formula for cosinesimilarity= dotproct of vectors/(magnitude of vector A)*(Magnitude of vector B)
     * 1 being identical and the more same vectors will be the more close the similarity score will be
     */
    private double cosineSimilarity(float[] vecA,float[]vecB ){
        double dotProd=0.0;
        double normA=0.0;
        double normB=0.0;

        for(int i=0;i<vecA.length;i++){
            dotProd+=vecA[i]*vecB[i];
            normA+=Math.pow(vecA[i],2);
            normB+=Math.pow(vecB[i],2);
        }
        return dotProd/(Math.sqrt(normA)*Math.sqrt(normB));
    }
}
