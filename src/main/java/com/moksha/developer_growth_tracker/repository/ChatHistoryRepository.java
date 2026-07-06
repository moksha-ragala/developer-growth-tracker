package com.moksha.developer_growth_tracker.repository;

import com.moksha.developer_growth_tracker.entity.ChatHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatHistoryRepository
        extends JpaRepository<ChatHistory, Long> {

    List<ChatHistory> findTop10ByEmailOrderByCreatedAtDesc(
            String email
    );

}