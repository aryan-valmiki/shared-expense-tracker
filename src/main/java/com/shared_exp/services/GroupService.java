package com.shared_exp.services;

import com.shared_exp.DTO.response.BalanceResponse;
import com.shared_exp.DTO.response.CreatedGroupResponse;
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
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GroupService {
    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;
    private final ExpenseParticipantRepository expenseParticipantRepository;

    public GroupService(GroupRepository groupRepository, UserRepository userRepository, ExpenseRepository expenseRepository, ExpenseParticipantRepository expenseParticipantRepository) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
        this.expenseRepository = expenseRepository;
        this.expenseParticipantRepository = expenseParticipantRepository;
    }

    public CreatedGroupResponse createGroup(String name) {
        if (groupRepository.existsByName(name)){
            throw new GroupException("Group already exists");
        }

        Group group = Group
                .builder()
                .name(name)
                .users(new HashSet<>())
                .build();

        Group createdGroup = groupRepository.save(group);

        return CreatedGroupResponse
                .builder()
                .id(createdGroup.getId())
                .name(createdGroup.getName())
                .users(createdGroup.getUsers().stream().map(User::getName).collect(Collectors.toSet()))
                .build();
    }

    public CreatedGroupResponse addMember(Integer groupId, Integer userId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new GroupException("Group not exists"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException("User not found"));

        if (group.getUsers().contains(user)) {
            throw new UserException("User already exists in group");
        }

        group.getUsers().add(user);

        Group alteredGroup = groupRepository.save(group);

        return CreatedGroupResponse
                .builder()
                .id(alteredGroup.getId())
                .name(alteredGroup.getName())
                .users(alteredGroup.getUsers().stream().map(User::getName).collect(Collectors.toSet()))
                .build();
    }

    public List<CreatedGroupResponse> getGroups() {
        List<Group> list = groupRepository.findAll();

        return list.stream().map(g ->
                CreatedGroupResponse
                        .builder()
                        .id(g.getId())
                        .name(g.getName())
                        .users(g.getUsers().stream().map(User::getName).collect(Collectors.toSet()))
                        .build()
                ).toList();
    }

    public List<BalanceResponse> getGroupBalances(Integer groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new GroupException("Group not found"));

        List<Expense> expenses = expenseRepository.findByGroup(group);

        List<BalanceResponse> balances = new ArrayList<>();

        for (Expense expense : expenses) {

            User payer = expense.getPaidBy();

            List<ExpenseParticipant> participants =
                    expenseParticipantRepository.findByExpense(expense);

            for (ExpenseParticipant ep : participants) {

                User participant = ep.getUser();

                if (participant.getId().equals(payer.getId())) {
                    continue;
                }

                balances.add(
                        BalanceResponse.builder()
                                .from(participant.getName())
                                .to(payer.getName())
                                .amount(ep.getShareAmount())
                                .build()
                );
            }
        }

        return balances;
    }
}
