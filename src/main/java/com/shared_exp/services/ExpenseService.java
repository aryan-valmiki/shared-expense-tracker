package com.shared_exp.services;

import com.shared_exp.DTO.request.CreateExpenseRequest;
import com.shared_exp.DTO.response.CreatedExpenseResponse;
import com.shared_exp.entities.Expense;
import com.shared_exp.entities.ExpenseParticipant;
import com.shared_exp.entities.Group;
import com.shared_exp.entities.User;
import com.shared_exp.exceptions.GroupException;
import com.shared_exp.exceptions.UserException;
import com.shared_exp.repositories.ExpenseParticipantRepository;
import com.shared_exp.repositories.ExpenseRepository;
import com.shared_exp.repositories.GroupRepository;
import com.shared_exp.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final ExpenseParticipantRepository expenseParticipantRepository;

    public ExpenseService(ExpenseRepository expenseRepository, GroupRepository groupRepository, UserRepository userRepository, ExpenseParticipantRepository expenseParticipantRepository) {
        this.expenseRepository = expenseRepository;
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
        this.expenseParticipantRepository = expenseParticipantRepository;
    }

    public CreatedExpenseResponse createExpense(CreateExpenseRequest request) {

        Group group = groupRepository.findById(request.getGroup())
                .orElseThrow(() -> new GroupException("Group not found"));

        User payer = userRepository.findById(request.getPaidBy())
                .orElseThrow(() -> new UserException("Payer not found"));

        Expense expense = Expense.builder()
                .group(group)
                .paidBy(payer)
                .description(request.getDescription())
                .amount(request.getAmount())
                .build();

        Expense createdExpense = expenseRepository.save(expense);

        int totalParticipants = request.getParticipants().size();
        double splitAmount = request.getAmount() / totalParticipants;

        List<ExpenseParticipant> participantsList = new ArrayList<>();

        for (Integer userId : request.getParticipants()) {

            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new UserException("User not found"));

            ExpenseParticipant ep = ExpenseParticipant.builder()
                    .expense(createdExpense)
                    .user(user)
                    .shareAmount(splitAmount)
                    .build();

            participantsList.add(ep);
        }

        List<ExpenseParticipant> savedParticipants =
                expenseParticipantRepository.saveAll(participantsList);

        HashMap<String, Double> map = new HashMap<>();

        for (ExpenseParticipant ep : savedParticipants) {
            map.put(ep.getUser().getName(), ep.getShareAmount());
        }

        return CreatedExpenseResponse.builder()
                .id(createdExpense.getId())
                .description(createdExpense.getDescription())
                .amount(createdExpense.getAmount())
                .group(createdExpense.getGroup().getName())
                .paidBy(createdExpense.getPaidBy().getName())
                .participants(map)
                .build();
    }

    public List<CreatedExpenseResponse> getExpensesByGroup(Integer groupId) {

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new GroupException("Group not found"));

        List<Expense> expenses = expenseRepository.findByGroup(group);

        List<CreatedExpenseResponse> responseList = new ArrayList<>();

        for (Expense expense : expenses) {

            HashMap<String, Double> participantsMap = new HashMap<>();

            List<ExpenseParticipant> participants =
                    expenseParticipantRepository.findByExpense(expense);

            for (ExpenseParticipant ep : participants) {
                participantsMap.put(
                        ep.getUser().getName(),
                        ep.getShareAmount()
                );
            }

            CreatedExpenseResponse response =
                    CreatedExpenseResponse.builder()
                            .id(expense.getId())
                            .description(expense.getDescription())
                            .amount(expense.getAmount())
                            .group(expense.getGroup().getName())
                            .paidBy(expense.getPaidBy().getName())
                            .participants(participantsMap)
                            .build();

            responseList.add(response);
        }

        return responseList;
    }
}
