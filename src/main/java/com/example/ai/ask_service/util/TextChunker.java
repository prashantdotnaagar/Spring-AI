package com.example.ai.ask_service.util;


import java.util.ArrayList;
import java.util.List;

public class TextChunker {
    public static List<String> chunkText(String text, int chunkSize, int overlap) {
        if (overlap >= chunkSize) {
            throw new IllegalArgumentException("Overlap must be less than chunkSize to avoid infinite loops.");
        }

        List<String> chunks = new ArrayList<>();
        int start = 0;
        while (start < text.length()) {
            int end = Math.min(start + chunkSize, text.length());
            chunks.add(text.substring(start, end));

            // Ensure we actually move forward
            start += (chunkSize - overlap);

            // Guard against reaching the end
            if (end == text.length()) break;
        }
        return chunks;
    }


}
