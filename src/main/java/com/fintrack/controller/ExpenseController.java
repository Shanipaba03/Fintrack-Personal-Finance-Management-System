
package com.fintrack.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fintrack.dto.ExpenseRequest;
import com.fintrack.entity.Expense;
import com.fintrack.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
public class ExpenseController {

    private final ExpenseService expenseService;

    // Constructor Injection
    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // Create Expense
    @PostMapping("/api/expenses")
    public Expense addExpense(
            @Valid @RequestBody ExpenseRequest request) {

        return expenseService.addExpense(request);
    }

    // Get All Expenses
    @GetMapping("/api/expenses")
    public List<Expense> getAllExpenses() {

        return expenseService.getAllExpenses();
    }

    // Update Expense
    @PutMapping("/api/expenses/{id}")
    public Expense updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequest request) {

        return expenseService.updateExpense(id, request);
    }

    // Delete Expense
    @DeleteMapping("/api/expenses/{id}")
    public String deleteExpense(@PathVariable Long id) {

        expenseService.deleteExpense(id);

        return "Expense deleted successfully!";
    }
}
