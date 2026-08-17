package com.moksha.developer_growth_tracker.repository;

import com.moksha.developer_growth_tracker.entity.ProgressHistory;
import com.moksha.developer_growth_tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgressHistoryRepository
        extends JpaRepository<ProgressHistory, Long> {

    List<ProgressHistory> findByUserOrderByCreatedAtDesc(
            User user
    );

    List<ProgressHistory> findTop30ByUserOrderByCreatedAtDesc(
            User user
    );

    List<ProgressHistory> findTop7ByUserOrderByCreatedAtDesc(
            User user
    );
}