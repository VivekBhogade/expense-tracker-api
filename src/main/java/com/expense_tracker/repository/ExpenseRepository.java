package com.expense_tracker.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.expense_tracker.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    // Find expenses ONLY for a specific user
    List<Expense> findByUserId(Long userId);
}