package com.smart.expense.repository;

import com.smart.expense.model.Expense;
import com.smart.expense.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUser(User user);
    List<Expense> findByUserAndDateBetween(User user, LocalDate start, LocalDate end);

    @Query("SELECT e.category, SUM(e.amount) FROM Expense e WHERE e.user = :user AND e.date >= :start AND e.date <= :end GROUP BY e.category")
    List<Object[]> sumByCategoryBetween(@Param("user") User user, @Param("start") LocalDate start, @Param("end") LocalDate end);
}
