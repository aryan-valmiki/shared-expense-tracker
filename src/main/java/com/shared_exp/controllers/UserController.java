package com.shared_exp.controllers;

import com.shared_exp.DTO.request.CreateUserRequest;
import com.shared_exp.DTO.response.ApiResponse;
import com.shared_exp.DTO.response.UserResponse;
import com.shared_exp.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<UserResponse>> createUser(
            @Valid
            @RequestBody CreateUserRequest request
            ){
        UserResponse response = userService.createUser(request);

        ApiResponse<UserResponse> apiResponse = new ApiResponse<>(true, "User Created", response);

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(){
        List<UserResponse> response = userService.getAllUsers();

        ApiResponse<List<UserResponse>> apiResponse = new ApiResponse<>(true, "User fetched", response);

        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
