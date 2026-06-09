package com.ecommerce.project.service;

import com.ecommerce.project.Repository.UserRepository;
import com.ecommerce.project.dto.UserRequest;
import com.ecommerce.project.dto.UserResponse;
import com.ecommerce.project.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse createUser(UserRequest userRequest) {

        User user = new User();

        updateUserFromRequest(user, userRequest);

        User savedUser = userRepository.save(user);

        return mapToUserResponse(savedUser);
    }

    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> mapToUserResponse(user))
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User Not Found : " + id));

        return mapToUserResponse(user);
    }

    public UserResponse updateUser(Long id, UserRequest userRequest) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User Not Found : " + id));

        updateUserFromRequest(existingUser, userRequest);

        User savedUser = userRepository.save(existingUser);

        return mapToUserResponse(savedUser);
    }

    public String deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User Not Found : " + id));

        userRepository.delete(user);

        return "User with id " + id + " deleted successfully";
    }

    private void updateUserFromRequest(User user, UserRequest userRequest) {

        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
    }

    private UserResponse mapToUserResponse(User user) {

        UserResponse response = new UserResponse();

        response.setUserId(user.getUserId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());

        return response;
    }
}