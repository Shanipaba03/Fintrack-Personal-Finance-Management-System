
package com.fintrack.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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

        return new ExpenseResponse(
                savedExpense.getId(),
                savedExpense.getTitle(),
                savedExpense.getAmount(),
                savedExpense.getCategory(),
                savedExpense.getType(),
                savedExpense.getTransactionDate()
        );
    }

    // Get All Expenses
    public List<ExpenseResponse> getAllExpenses() {

        List<Expense> expenses = expenseRepository.findAll();

        return expenses.stream()
                .map(expense -> new ExpenseResponse(
                        expense.getId(),
                        expense.getTitle(),
                        expense.getAmount(),
                        expense.getCategory(),
                        expense.getType(),
                        expense.getTransactionDate()
                ))
                .toList();
    }

    // Get Expenses by Transaction Type
    public List<ExpenseResponse> getTransactionsByType(TransactionType type) {

        List<Expense> expenses = expenseRepository.findByType(type);

        return expenses.stream()
                .map(expense -> new ExpenseResponse(
                        expense.getId(),
                        expense.getTitle(),
                        expense.getAmount(),
                        expense.getCategory(),
                        expense.getType(),
                        expense.getTransactionDate()
                ))
                .toList();
    }

    // Get Transactions by Category
    public List<ExpenseResponse> getTransactionsByCategory(String category) {

        List<Expense> expenses = expenseRepository.findByCategory(category);

        return expenses.stream()
                .map(expense -> new ExpenseResponse(
                        expense.getId(),
                        expense.getTitle(),
                        expense.getAmount(),
                        expense.getCategory(),
                        expense.getType(),
                        expense.getTransactionDate()
                ))
                .toList();
    }

    // Get Transactions by Date Range
    public List<ExpenseResponse> getTransactionsByDateRange(
            LocalDate startDate,
            LocalDate endDate) {

        List<Expense> expenses =
                expenseRepository.findByTransactionDateBetween(startDate, endDate);

        return expenses.stream()
                .map(expense -> new ExpenseResponse(
                        expense.getId(),
                        expense.getTitle(),
                        expense.getAmount(),
                        expense.getCategory(),
                        expense.getType(),
                        expense.getTransactionDate()
                ))
                .toList();
    }

    // Get Paginated Expenses
    public Page<ExpenseResponse> getPaginatedExpenses(Pageable pageable) {

        Page<Expense> expenses = expenseRepository.findAll(pageable);

        return expenses.map(expense -> new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getType(),
                expense.getTransactionDate()
        ));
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

        return new ExpenseResponse(
                updatedExpense.getId(),
                updatedExpense.getTitle(),
                updatedExpense.getAmount(),
                updatedExpense.getCategory(),
                updatedExpense.getType(),
                updatedExpense.getTransactionDate()
        );
    }

    // Delete Expense
    public void deleteExpense(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        expenseRepository.delete(expense);
    }
}
