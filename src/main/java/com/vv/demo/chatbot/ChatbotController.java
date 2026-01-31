package com.vv.demo.chatbot;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping( "/api" )
public class ChatbotController {

    private final ChatClient chatClient;

    public ChatbotController( ChatClient.Builder chatClientBuilder ) {
        this.chatClient = chatClientBuilder.build();
    }

    public record ChatRequest(String message) {
    }

    public record ChatResponse(String answer) {
    }

    @PostMapping( "/chat" )
    public ChatResponse chat( @RequestBody ChatRequest request ) {
        String answer = chatClient
                .prompt()
                .system( "You are a helpful assistant. Keep answers concise." )
                .user( request.message() )
                .call()
                .content();

        return new ChatResponse( answer );
    }
}
