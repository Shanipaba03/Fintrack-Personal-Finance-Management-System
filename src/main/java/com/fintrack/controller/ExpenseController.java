
package com.fintrack.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fintrack.dto.DashboardSummary;
import com.fintrack.dto.ExpenseRequest;
import com.fintrack.dto.ExpenseResponse;
import com.fintrack.entity.TransactionType;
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
    public ExpenseResponse addExpense(
            @Valid @RequestBody ExpenseRequest request) {

        return expenseService.addExpense(request);
    }

    // Get All Expenses
    @GetMapping("/api/expenses")
    public List<ExpenseResponse> getAllExpenses() {

        return expenseService.getAllExpenses();
    }

    // Get Transactions by Type
    @GetMapping("/api/expenses/filter")
    public List<ExpenseResponse> getTransactionsByType(
            @RequestParam TransactionType type) {

        return expenseService.getTransactionsByType(type);
    }

    // Get Transactions by Category ID
    @GetMapping("/api/expenses/category")
    public List<ExpenseResponse> getTransactionsByCategory(
            @RequestParam Long categoryId) {

        return expenseService.getTransactionsByCategory(categoryId);
    }

    // Get Transactions by Date Range
    @GetMapping("/api/expenses/date-range")
    public List<ExpenseResponse> getTransactionsByDateRange(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate) {

        return expenseService.getTransactionsByDateRange(
                startDate, endDate);
    }

    // Get Paginated Expenses
    @GetMapping("/api/expenses/paginated")
    public Page<ExpenseResponse> getPaginatedExpenses(
            Pageable pageable) {

        return expenseService.getPaginatedExpenses(pageable);
    }

    // Dashboard Summary
    @GetMapping("/api/dashboard/summary")
    public DashboardSummary getDashboardSummary() {

        return expenseService.getDashboardSummary();
    }

    // Update Expense
    @PutMapping("/api/expenses/{id}")
    public ExpenseResponse updateExpense(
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
