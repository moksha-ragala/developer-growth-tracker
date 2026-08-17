package com.moksha.developer_growth_tracker.repository;

import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.entity.UserSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserSkillRepository
        extends JpaRepository<UserSkill, Long> {

    List<UserSkill> findByUser(User user);

    Optional<UserSkill> findByIdAndUser(
            Long id,
            User user
    );

    boolean existsByUserAndSkill(
            User user,
            String skill
    );
}