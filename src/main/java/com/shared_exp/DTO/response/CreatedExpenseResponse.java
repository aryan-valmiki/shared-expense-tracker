package com.shared_exp.DTO.response;

import com.shared_exp.entities.ExpenseParticipant;
import com.shared_exp.entities.Group;
import com.shared_exp.entities.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatedExpenseResponse {
    private Integer id;
    private String description;
    private Double amount;
    private String group;
    private String paidBy;
    private Map<String, Double> participants;
}
