package com.alpharecon.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.alpharecon.dto.UserRequest;
import com.alpharecon.dto.UserResponse;
import com.alpharecon.entity.UserRecord;
import com.alpharecon.exception.ResourceNotFoundException;
import com.alpharecon.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UserResponse getUserById(Long id) {
        UserRecord user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return mapToResponse(user);
    }

    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        UserRecord user = new UserRecord();
        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(request.getEmail().trim());
        user.setNote(request.getNote().trim());

        return mapToResponse(userRepository.save(user));
    }

    public UserResponse updateUser(Long id, UserRequest request) {
        UserRecord existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (userRepository.existsByEmailIgnoreCaseAndIdNot(request.getEmail(), id)) {
            throw new IllegalArgumentException("Email already exists");
        }

        existingUser.setFirstName(request.getFirstName().trim());
        existingUser.setLastName(request.getLastName().trim());
        existingUser.setEmail(request.getEmail().trim());
        existingUser.setNote(request.getNote().trim());

        return mapToResponse(userRepository.save(existingUser));
    }

    public void deleteUser(Long id) {
        UserRecord existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        userRepository.delete(existingUser);
    }

    private UserResponse mapToResponse(UserRecord user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setNote(user.getNote());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }
}