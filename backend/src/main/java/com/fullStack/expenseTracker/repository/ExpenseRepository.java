package com.fullStack.expenseTracker.repository;

import com.fullStack.expenseTracker.models.Expense;
import com.fullStack.expenseTracker.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // ✅ get expenses by logged-in user
    List<Expense> findByUser(User user);
}
