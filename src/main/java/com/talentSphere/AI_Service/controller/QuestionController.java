package com.talentSphere.AI_Service.controller;

import com.talentSphere.AI_Service.DTO.QuestionRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class QuestionController {
    private final ChatClient chatClient;

    public QuestionController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping("/generate")
    public String generateQuestions(@RequestBody QuestionRequest request) {
        String prompt = "You are a technical interviewer. " +
                "Generate 5 interview questions for a " + request.getTechStack() + " developer. " +
                "Base the questions on this resume text: " + request.getResumeText();

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
