package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.entity.ChatHistory;
import com.moksha.developer_growth_tracker.repository.ChatHistoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatHistoryService {

    private final ChatHistoryRepository repository;

    public ChatHistoryService(
            ChatHistoryRepository repository) {

        this.repository = repository;
    }

    public void saveUserMessage(
            String email,
            String message) {

        ChatHistory chat = new ChatHistory();

        chat.setEmail(email);
        chat.setRole("USER");
        chat.setMessage(message);
        chat.setCreatedAt(LocalDateTime.now());

        repository.save(chat);
    }

    public void saveAIMessage(
            String email,
            String message) {

        ChatHistory chat = new ChatHistory();

        chat.setEmail(email);
        chat.setRole("AI");
        chat.setMessage(message);
        chat.setCreatedAt(LocalDateTime.now());

        repository.save(chat);
    }

    public List<ChatHistory> getRecentMessages(
            String email) {

        return repository
                .findTop10ByEmailOrderByCreatedAtDesc(
                        email
                );
    }

}