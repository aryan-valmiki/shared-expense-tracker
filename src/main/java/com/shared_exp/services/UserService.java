package com.shared_exp.services;

import com.shared_exp.DTO.request.CreateUserRequest;
import com.shared_exp.DTO.response.UserResponse;
import com.shared_exp.entities.User;
import com.shared_exp.exceptions.UserException;
import com.shared_exp.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())){
            throw new UserException("User already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();

        User createdUser = userRepository.save(user);

        return UserResponse.builder()
                .id(createdUser.getId())
                .name(createdUser.getName())
                .email(createdUser.getEmail())
                .build();
    }

    public List<UserResponse> getAllUsers() {
        List<User> list = userRepository.findAll();

        return list.stream()
                .map(u -> UserResponse
                        .builder()
                        .id(u.getId())
                        .name(u.getName())
                        .email(u.getEmail())
                        .build()
                ).toList();
    }
}
