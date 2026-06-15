package com.summarizer.ai.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.ai.chat.client.ChatClient;

@RestController
@RequestMapping("/api")
public class SummarizeController {

    private final ChatClient chatClient;

    public SummarizeController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/summarize")
    public String summarize(@RequestBody String text) {
        return chatClient.prompt()
                .user("Summarize this text: " + text)
                .call()
                .content();
    }
}
