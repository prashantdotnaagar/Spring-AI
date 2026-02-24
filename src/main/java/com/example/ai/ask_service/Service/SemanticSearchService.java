package com.example.ai.ask_service.Service;

import com.example.ai.ask_service.Repository.DocumentChunkRepository;
import com.example.ai.ask_service.model.DocumentChunk;
import com.example.ai.ask_service.util.ChunkProjection;
import jakarta.annotation.PostConstruct;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SemanticSearchService {
    private final EmbeddingModel embeddingModel;
    private final List<String>documents=new ArrayList<>();
    private final List<float[]>documentVectors=new ArrayList<>();
    private final ChatClient chatClient;
    public SemanticSearchService(EmbeddingModel embeddingModel, ChatClient.Builder builder, DocumentChunkRepository repository) {
        this.embeddingModel = embeddingModel;
        this.chatClient = builder.build();
        this.repository = repository;
    }
    private final DocumentChunkRepository repository;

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

    public String searchDocument(String query) {

        float[] queryVector = embeddingModel.embed(query);
        String vectorString = vectorToString(queryVector);

        List<ChunkProjection> results =
                repository.findTopKSimilar(vectorString, 3);

        String context = results.stream()
                .map(ChunkProjection::getContent)
                .collect(Collectors.joining("\n\n"));

        String prompt = """
            You are an AI assistant.
            Use ONLY the context below to answer the question.
            If the answer is not in the context, say you don't know.

            Context:
            %s

            Question:
            %s
            """.formatted(context, query);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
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
