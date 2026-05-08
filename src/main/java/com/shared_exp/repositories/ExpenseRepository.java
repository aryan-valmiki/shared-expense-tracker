package com.shared_exp.repositories;

import com.shared_exp.entities.Expense;
import com.shared_exp.entities.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    List<Expense> findByGroup(Group group);
}
