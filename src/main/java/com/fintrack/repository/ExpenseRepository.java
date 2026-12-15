
package com.fintrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fintrack.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

}
