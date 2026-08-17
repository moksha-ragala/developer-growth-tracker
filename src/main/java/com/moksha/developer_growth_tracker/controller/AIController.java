package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.request.ChatRequest;
import com.moksha.developer_growth_tracker.dto.response.ChatResponse;
import com.moksha.developer_growth_tracker.service.AIService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin
public class AIController {

    private final AIService aiService;

    public AIController(
            AIService aiService) {

        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(
            @RequestBody ChatRequest request) {

        String reply =
                aiService.chat(
                        request.getEmail(),
                        request.getMessage()
                );

        return new ChatResponse(reply);
    }
}