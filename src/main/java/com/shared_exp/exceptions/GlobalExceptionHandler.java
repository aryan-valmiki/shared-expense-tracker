package com.shared_exp.exceptions;

import com.shared_exp.DTO.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserException.class)
    public ResponseEntity<ApiResponse<String>> userExceptionHandler(UserException ex){
        ApiResponse<String> response = new ApiResponse<>(false, ex.getMessage(), "No data");
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(GroupException.class)
    public ResponseEntity<ApiResponse<String>> groupExceptionHandler(GroupException ex){
        ApiResponse<String> response = new ApiResponse<>(false, ex.getMessage(), "No data");
        return ResponseEntity.badRequest().body(response);
    }
}
