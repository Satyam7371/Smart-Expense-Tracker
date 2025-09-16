package com.smart.expense.controller;

import com.smart.expense.dto.IncomeDto;
import com.smart.expense.model.Income;
import com.smart.expense.service.IncomeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/incomes")
public class IncomeController {
    private final IncomeService incomeService;

    public IncomeController(IncomeService incomeService) {
        this.incomeService = incomeService;
    }

    @PostMapping
    public ResponseEntity<Income> create(@Valid @RequestBody IncomeDto dto, Authentication auth) {
        String username = auth.getName();
        Income i = incomeService.createIncome(username, dto);
        return ResponseEntity.ok(i);
    }

    @GetMapping
    public ResponseEntity<List<Income>> list(Authentication auth) {
        return ResponseEntity.ok(incomeService.listIncomes(auth.getName()));
    }
}
