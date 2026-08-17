package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.request.UserSkillRequest;
import com.moksha.developer_growth_tracker.dto.response.UserSkillResponse;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.entity.UserSkill;
import com.moksha.developer_growth_tracker.exception.ResourceAlreadyExistsException;
import com.moksha.developer_growth_tracker.exception.ResourceNotFoundException;
import com.moksha.developer_growth_tracker.mapper.UserSkillMapper;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import com.moksha.developer_growth_tracker.repository.UserSkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserSkillService {

    private final UserRepository userRepository;

    private final UserSkillRepository userSkillRepository;

    private final UserSkillMapper userSkillMapper;

    public UserSkillService(
            UserRepository userRepository,
            UserSkillRepository userSkillRepository,
            UserSkillMapper userSkillMapper) {

        this.userRepository = userRepository;
        this.userSkillRepository = userSkillRepository;
        this.userSkillMapper = userSkillMapper;
    }

    public UserSkillResponse addSkill(
            String email,
            UserSkillRequest request) {

        User user = getUser(email);

        if (userSkillRepository.existsByUserAndSkill(
                user,
                request.getSkill())) {

            throw new ResourceAlreadyExistsException(
                    "Skill already exists."
            );
        }

        UserSkill skill = userSkillMapper.toEntity(
                request,
                user
        );

        userSkillRepository.save(skill);

        return userSkillMapper.toResponse(skill);
    }

    public List<UserSkillResponse> getSkills(
            String email) {

        User user = getUser(email);

        return userSkillRepository
                .findByUser(user)
                .stream()
                .map(userSkillMapper::toResponse)
                .toList();
    }

    public UserSkillResponse updateSkill(
            Long id,
            String email,
            UserSkillRequest request) {

        User user = getUser(email);

        UserSkill skill =
                userSkillRepository
                        .findByIdAndUser(id, user)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Skill not found."
                                ));

        skill.setSkill(request.getSkill());
        skill.setLevel(request.getLevel());

        userSkillRepository.save(skill);

        return userSkillMapper.toResponse(skill);
    }

    public void deleteSkill(
            Long id,
            String email) {

        User user = getUser(email);

        UserSkill skill =
                userSkillRepository
                        .findByIdAndUser(id, user)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Skill not found."
                                ));

        userSkillRepository.delete(skill);
    }

    public List<String> getUserSkills(
            User user) {

        return userSkillRepository
                .findByUser(user)
                .stream()
                .map(UserSkill::getSkill)
                .toList();
    }

    private User getUser(
            String email) {

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found."
                        ));
    }
}