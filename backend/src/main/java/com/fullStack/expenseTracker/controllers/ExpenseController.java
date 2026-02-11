package com.fullStack.expenseTracker.controllers;

import com.fullStack.expenseTracker.models.Expense;
import com.fullStack.expenseTracker.services.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/mywallet/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Expense> create(@RequestBody Expense expense) {
        return ResponseEntity.ok(expenseService.saveExpense(expense));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Expense>> getAll() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getById(@PathVariable Long id) {
        Optional<Expense> exp = expenseService.getExpenseById(id);
        return exp.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // UPDATE — SAFE
    @PutMapping("/{id}")
    public ResponseEntity<Expense> update(
            @PathVariable Long id,
            @RequestBody Expense updated) {

        Optional<Expense> optionalExpense = expenseService.getExpenseById(id);

        if (optionalExpense.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Expense exp = optionalExpense.get();

        exp.setTitle(updated.getTitle());
        exp.setAmount(updated.getAmount());
        exp.setCategory(updated.getCategory());
        exp.setDate(updated.getDate());
        exp.setNote(updated.getNote());

        Expense saved = expenseService.saveExpense(exp);

        return ResponseEntity.ok(saved);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.ok().build();
    }
}
