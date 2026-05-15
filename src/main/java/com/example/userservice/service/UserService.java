package com.example.userservice.service;

import com.example.userservice.dto.UserRequest;
import com.example.userservice.dto.UserResponse;
import com.example.userservice.entity.User;
import com.example.userservice.mapper.UserMapper;
import com.example.userservice.repository.UserRepository;
import com.example.userservice.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventPublisherService eventPublisher;

    public UserResponse createUser(UserRequest request) {
        logger.info("Creating user with email: {}", request.getEmail());

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User with email " + request.getEmail() + " already exists");
        }

        User user = UserMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        logger.info("User created with id: {}", savedUser.getId());

        eventPublisher.sendUserEvent("CREATE", savedUser.getEmail());

        return UserMapper.toResponse(savedUser);
    }

    public List<UserResponse> getAllUsers() {
        logger.info("Getting all users");
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        logger.info("Getting user by id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        return UserMapper.toResponse(user);
    }

    public UserResponse getUserByEmail(String email) {
        logger.info("Getting user by email: {}", email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
        return UserMapper.toResponse(user);
    }

    public UserResponse updateUser(Long id, UserRequest request) {
        logger.info("Updating user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        if (!user.getEmail().equals(request.getEmail())) {
            if (userRepository.findByEmail(request.getEmail()).isPresent()) {
                throw new RuntimeException("Email " + request.getEmail() + " is already taken");
            }
        }

        UserMapper.updateEntity(user, request);
        User updatedUser = userRepository.save(user);
        logger.info("User updated with id: {}", updatedUser.getId());

        return UserMapper.toResponse(updatedUser);
    }

    public void deleteUser(Long id) {
        logger.info("Deleting user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        String email = user.getEmail();

        userRepository.deleteById(id);
        logger.info("User deleted with id: {}", id);

        eventPublisher.sendUserEvent("DELETE", email);
    }
}