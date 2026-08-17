package com.moksha.developer_growth_tracker.repository;

import com.moksha.developer_growth_tracker.entity.Goal;
import com.moksha.developer_growth_tracker.entity.GoalStatus;
import com.moksha.developer_growth_tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GoalRepository extends JpaRepository<Goal, Long> {

    List<Goal> findByUser(User user);

    Optional<Goal> findByIdAndUser(Long id, User user);

    List<Goal> findByUserAndStatus(User user, GoalStatus status);

    boolean existsByUserAndTitle(User user, String title);

}