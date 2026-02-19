package com.example.ai.ask_service.Service;

import com.example.ai.ask_service.DTO.PersonDTO;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ExtractService {

    private final ChatClient chatClient;

    public ExtractService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public PersonDTO extract(String text){
        return chatClient.prompt()
                .system("""
                    You are a strict JSON generator.
                    Return ONLY valid JSON.
                    Do not include explanations.
                    Do not include markdown.
                """)
                .user("""
                    Extract name, age and city from:

                    %s

                    Return JSON:
                    {
                      "name": "",
                      "age": 0,
                      "city": ""
                    }
                """.formatted(text))
                .call()
                .entity(PersonDTO.class);
    }
}
