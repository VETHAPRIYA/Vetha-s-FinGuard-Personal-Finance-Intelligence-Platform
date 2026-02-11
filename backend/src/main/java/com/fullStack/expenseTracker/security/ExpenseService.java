package com.fullStack.expenseTracker.services;

import com.fullStack.expenseTracker.models.Expense;

import java.util.List;
import java.util.Optional;

public interface ExpenseService {

    Expense saveExpense(Expense expense);

    List<Expense> getAllExpenses();

    Optional<Expense> getExpenseById(Long id);

    void deleteExpense(Long id);
}
