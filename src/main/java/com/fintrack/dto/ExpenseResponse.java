
package com.fintrack.dto;

import java.math.BigDecimal;

import com.fintrack.entity.TransactionType;

public class ExpenseResponse {

    private final Long id;
    private final String title;
    private final BigDecimal amount;
    private final String category;
    private final TransactionType type;

    public ExpenseResponse(
            Long id,
            String title,
            BigDecimal amount,
            String category,
            TransactionType type) {

        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.type = type;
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

    public String getCategory() {
        return category;
    }

    public TransactionType getType() {
        return type;
    }
}
