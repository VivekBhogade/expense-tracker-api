package com.expense_tracker.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense_tracker.entity.Expense;
import com.expense_tracker.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

	private final ExpenseService expenseService;

	public ExpenseController(ExpenseService expenseService) {
		this.expenseService = expenseService;
	}

	@GetMapping
	public List<Expense> getMyExpenses(Authentication authentication) {
		// "Authentication" holds the logged-in user's details
		String currentUsername = authentication.getName();
		return expenseService.getUserExpenses(currentUsername);
	}

	@PostMapping
	public Expense addExpense(@Valid @RequestBody Expense expense, Authentication authentication) {
		String currentUsername = authentication.getName();
		return expenseService.createExpense(currentUsername, expense);
	}
}