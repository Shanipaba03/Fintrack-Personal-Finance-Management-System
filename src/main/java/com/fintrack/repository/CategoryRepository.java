
package com.fintrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fintrack.entity.Category;
import com.fintrack.entity.TransactionType;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Find categories by transaction type
    List<Category> findByType(TransactionType type);

    // Find category by name
    List<Category> findByName(String name);
}
