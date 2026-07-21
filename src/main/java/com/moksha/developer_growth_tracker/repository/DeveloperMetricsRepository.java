package com.moksha.developer_growth_tracker.repository;

import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeveloperMetricsRepository
        extends JpaRepository<DeveloperMetrics, Long> {

    Optional<DeveloperMetrics> findByUser(User user);

}