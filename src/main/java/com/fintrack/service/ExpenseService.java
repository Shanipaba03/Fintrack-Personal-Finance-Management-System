
package com.fintrack.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fintrack.dto.DashboardSummary;
import com.fintrack.dto.ExpenseRequest;
import com.fintrack.dto.ExpenseResponse;
import com.fintrack.entity.Expense;
import com.fintrack.entity.TransactionType;
import com.fintrack.repository.ExpenseRepository;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // Create Expense
    public ExpenseResponse addExpense(ExpenseRequest request) {

        Expense expense = new Expense();

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setType(request.getType());
        expense.setTransactionDate(request.getTransactionDate());

        Expense savedExpense = expenseRepository.save(expense);

        return convertToResponse(savedExpense);
    }

    // Get All Expenses
    public List<ExpenseResponse> getAllExpenses() {

        return expenseRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Filter by Transaction Type
    public List<ExpenseResponse> getTransactionsByType(TransactionType type) {

        return expenseRepository.findByType(type)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Filter by Category
    public List<ExpenseResponse> getTransactionsByCategory(String category) {

        return expenseRepository.findByCategory(category)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Filter by Date Range
    public List<ExpenseResponse> getTransactionsByDateRange(
            LocalDate startDate,
            LocalDate endDate) {

        return expenseRepository
                .findByTransactionDateBetween(startDate, endDate)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Pagination and Sorting
    public Page<ExpenseResponse> getPaginatedExpenses(Pageable pageable) {

        return expenseRepository.findAll(pageable)
                .map(this::convertToResponse);
    }

    // Update Expense
    public ExpenseResponse updateExpense(Long id, ExpenseRequest request) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setType(request.getType());
        expense.setTransactionDate(request.getTransactionDate());

        Expense updatedExpense = expenseRepository.save(expense);

        return convertToResponse(updatedExpense);
    }

    // Delete Expense
    public void deleteExpense(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        expenseRepository.delete(expense);
    }

    // Get Total by Transaction Type
    public BigDecimal getTotalByType(TransactionType type) {

        BigDecimal total = expenseRepository.sumAmountByType(type);

        return total != null ? total : BigDecimal.ZERO;
    }


     
      // Get Dashboard Summary
    public DashboardSummary getDashboardSummary() {

    BigDecimal totalIncome = getTotalByType(TransactionType.INCOME);

    BigDecimal totalExpenses = getTotalByType(TransactionType.EXPENSE);

    BigDecimal balance = totalIncome.subtract(totalExpenses);

    return new DashboardSummary(
            totalIncome,
            totalExpenses,
            balance
    );
    }

    // Convert Entity to Response DTO
    private ExpenseResponse convertToResponse(Expense expense) {

        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getType(),
                expense.getTransactionDate()
        );
    }
}
