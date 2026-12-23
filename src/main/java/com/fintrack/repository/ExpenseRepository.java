
package com.fintrack.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fintrack.entity.Expense;
import com.fintrack.entity.TransactionType;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Find transactions by type
    List<Expense> findByType(TransactionType type);

    // Find transactions by category
    List<Expense> findByCategory(String category);

    // Find transactions within a date range
    List<Expense> findByTransactionDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    // Calculate total amount by transaction type
    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.type = :type")
    BigDecimal sumAmountByType(@Param("type") TransactionType type);
}
