package com.smart.expense.controller;

import com.smart.expense.dto.ExpenseDto;
import com.smart.expense.model.Expense;
import com.smart.expense.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ResponseEntity<Expense> create(@Valid @RequestBody ExpenseDto dto, Authentication auth) {
        String username = auth.getName();
        Expense e = expenseService.createExpense(username, dto);
        return ResponseEntity.ok(e);
    }

    @GetMapping
    public ResponseEntity<List<Expense>> list(Authentication auth) {
        return ResponseEntity.ok(expenseService.listExpenses(auth.getName()));
    }
}
