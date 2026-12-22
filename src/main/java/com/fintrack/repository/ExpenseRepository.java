package com.fintrack.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fintrack.entity.Expense;
import com.fintrack.entity.TransactionType;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByType(TransactionType type);

    List<Expense> findByCategory(String category);

    List<Expense> findByTransactionDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );
}