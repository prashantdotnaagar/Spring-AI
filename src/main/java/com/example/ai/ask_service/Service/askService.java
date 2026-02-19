package com.example.ai.ask_service.Service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class askService {
    private final ChatClient chatClient;

    public askService(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }

    public String askQuestion(String question){
        return chatClient
                .prompt()
                .user(question)
                .call()
                .content();
    }

}
