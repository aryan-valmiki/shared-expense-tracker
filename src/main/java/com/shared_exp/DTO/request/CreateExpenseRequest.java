package com.shared_exp.DTO.request;

import com.shared_exp.entities.Group;
import com.shared_exp.entities.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateExpenseRequest {

    @NotBlank(message = "Description required")
    private String description;

    @NotNull(message = "Paid amount required")
    private Double amount;

    @NotNull(message = "group id required")
    private Integer group;

    @NotNull(message = "paid by id required")
    private Integer paidBy;

    private List<Integer> participants;
}
