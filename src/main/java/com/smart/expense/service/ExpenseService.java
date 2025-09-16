package com.smart.expense.service;

import com.smart.expense.dto.ExpenseDto;
import com.smart.expense.model.Expense;
import com.smart.expense.model.User;
import com.smart.expense.repository.ExpenseRepository;
import com.smart.expense.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    public Expense createExpense(String username, ExpenseDto dto) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Expense e = new Expense();
        e.setTitle(dto.getTitle());
        e.setAmount(dto.getAmount());
        e.setDate(dto.getDate());
        e.setCategory(dto.getCategory());
        e.setUser(user);
        return expenseRepository.save(e);
    }

    public List<Expense> listExpenses(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return expenseRepository.findByUser(user);
    }
}
