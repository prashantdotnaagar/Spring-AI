package com.example.ai.ask_service.Repository;

import com.example.ai.ask_service.model.DocumentChunk;
import com.example.ai.ask_service.util.ChunkProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface DocumentChunkRepository extends JpaRepository<DocumentChunk,Long> {

    @Query(value = """
    SELECT id, document_name, chunk_index, content
    FROM document_chunks
    ORDER BY embedding <-> CAST(:embedding AS vector)
    LIMIT :limit
    """, nativeQuery = true)
    List<ChunkProjection> findTopKSimilar(
            @Param("embedding") String embedding,
            @Param("limit") int limit
    );


    @Modifying
    @Transactional
    @Query(value = """
    INSERT INTO document_chunks
    (document_name, chunk_index, content, embedding)
    VALUES (:name, :index, :content, CAST(:embedding AS vector))
    """, nativeQuery = true)
    void insertChunk(
            @Param("name") String name,
            @Param("index") int index,
            @Param("content") String content,
            @Param("embedding") String embedding
    );
}
