package com.example.ai.ask_service.model;


import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "document_chunks")
public class DocumentChunk {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String documentName;

    private Integer chunkIndex;

    @Column(columnDefinition = "TEXT")
    private String content;

}
