package com.shared_exp.controllers;

import com.shared_exp.DTO.request.CreateExpenseRequest;
import com.shared_exp.DTO.response.ApiResponse;
import com.shared_exp.DTO.response.CreatedExpenseResponse;
import com.shared_exp.services.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<CreatedExpenseResponse>> createExpense(
            @Valid
            @RequestBody CreateExpenseRequest request
            ){
        CreatedExpenseResponse response = expenseService.createExpense(request);

        ApiResponse<CreatedExpenseResponse> apiResponse = new ApiResponse<>(true, "Expense Created", response);

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<ApiResponse<List<CreatedExpenseResponse>>> getExpenseByGroup(
            @PathVariable Integer groupId
    ){
        List<CreatedExpenseResponse> response = expenseService.getExpensesByGroup(groupId);

        ApiResponse<List<CreatedExpenseResponse>> apiResponse = new ApiResponse<>(true, "Expense fetched", response);

        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }}
