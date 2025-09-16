package com.smart.expense.service;

import com.smart.expense.model.User;
import com.smart.expense.repository.ExpenseRepository;
import com.smart.expense.repository.IncomeRepository;
import com.smart.expense.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {
    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;
    private final IncomeRepository incomeRepository;

    public ReportService(UserRepository userRepository, ExpenseRepository expenseRepository, IncomeRepository incomeRepository) {
        this.userRepository = userRepository;
        this.expenseRepository = expenseRepository;
        this.incomeRepository = incomeRepository;
    }

    public Map<String, Object> monthlyReport(String username, int year, int month) {
        User user = userRepository.findByUsername(username).orElseThrow();
        YearMonth ym = YearMonth.of(year, month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        List<?> expenses = expenseRepository.findByUserAndDateBetween(user, start, end);
        List<?> incomes = incomeRepository.findByUserAndDateBetween(user, start, end);

        BigDecimal totalExpense = ((List<com.smart.expense.model.Expense>) expenses).stream()
                .map(e -> e.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalIncome = ((List<com.smart.expense.model.Income>) incomes).stream()
                .map(i -> i.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> expenseByCategory = new HashMap<>();
        List<Object[]> sums = expenseRepository.sumByCategoryBetween(user, start, end);
        for (Object[] row : sums) {
            expenseByCategory.put(((Enum)row[0]).name(), (BigDecimal) row[1]);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("totalExpense", totalExpense);
        result.put("totalIncome", totalIncome);
        result.put("expenseByCategory", expenseByCategory);
        result.put("net", totalIncome.subtract(totalExpense));
        return result;
    }
}
