package com.smart.expense.service;

import com.smart.expense.dto.IncomeDto;
import com.smart.expense.model.Income;
import com.smart.expense.model.User;
import com.smart.expense.repository.IncomeRepository;
import com.smart.expense.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncomeService {
    private final IncomeRepository incomeRepository;
    private final UserRepository userRepository;

    public IncomeService(IncomeRepository incomeRepository, UserRepository userRepository) {
        this.incomeRepository = incomeRepository;
        this.userRepository = userRepository;
    }

    public Income createIncome(String username, IncomeDto dto) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Income i = new Income();
        i.setSource(dto.getSource());
        i.setAmount(dto.getAmount());
        i.setDate(dto.getDate());
        i.setCategory(dto.getCategory());
        i.setUser(user);
        return incomeRepository.save(i);
    }

    public List<Income> listIncomes(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return incomeRepository.findByUser(user);
    }
}
