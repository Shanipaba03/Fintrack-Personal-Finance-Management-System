
package com.fintrack.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fintrack.entity.TransactionType;

public class ExpenseResponse {

    private final Long id;
    private final String title;
    private final BigDecimal amount;
    private final Long categoryId;
    private final String categoryName;
    private final TransactionType type;
    private final LocalDate transactionDate;

    public ExpenseResponse(
            Long id,
            String title,
            BigDecimal amount,
            Long categoryId,
            String categoryName,
            TransactionType type,
            LocalDate transactionDate) {

        this.id = id;
        this.title = title;
        this.amount = amount;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.type = type;
        this.transactionDate = transactionDate;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public TransactionType getType() {
        return type;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }
}

