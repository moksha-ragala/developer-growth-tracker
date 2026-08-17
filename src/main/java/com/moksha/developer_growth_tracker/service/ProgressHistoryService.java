package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.response.ProgressHistoryResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.ProgressHistory;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.exception.ResourceNotFoundException;
import com.moksha.developer_growth_tracker.mapper.ProgressHistoryMapper;
import com.moksha.developer_growth_tracker.repository.ProgressHistoryRepository;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProgressHistoryService {

    private final ProgressHistoryRepository progressHistoryRepository;
    private final ProgressHistoryMapper progressHistoryMapper;
    private final UserRepository userRepository;

    public ProgressHistoryService(
            ProgressHistoryRepository progressHistoryRepository,
            ProgressHistoryMapper progressHistoryMapper,
            UserRepository userRepository) {

        this.progressHistoryRepository = progressHistoryRepository;
        this.progressHistoryMapper = progressHistoryMapper;
        this.userRepository = userRepository;
    }

    public void saveHistory(User user, DeveloperMetrics metrics) {

        ProgressHistory history =
                progressHistoryMapper.toEntity(user, metrics);

        progressHistoryRepository.save(history);
    }

    public List<ProgressHistoryResponse> getHistory(String email) {

        User user = getUser(email);

        return progressHistoryRepository
                .findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(progressHistoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<ProgressHistoryResponse> getWeeklyHistory(String email) {

        User user = getUser(email);

        return progressHistoryRepository
                .findTop7ByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(progressHistoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<ProgressHistoryResponse> getMonthlyHistory(String email) {

        User user = getUser(email);

        return progressHistoryRepository
                .findTop30ByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(progressHistoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    private User getUser(String email) {

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }
}