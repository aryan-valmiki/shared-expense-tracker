package com.shared_exp.repositories;

import com.shared_exp.entities.Expense;
import com.shared_exp.entities.ExpenseParticipant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseParticipantRepository extends JpaRepository<ExpenseParticipant, Integer> {
    List<ExpenseParticipant> findByExpense(Expense expense);
}
