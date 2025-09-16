package com.smart.expense.dto;

import com.smart.expense.model.Category;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class IncomeDto {
    private Long id;

    @NotBlank
    private String source;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal amount;

    @NotNull
    private LocalDate date;

    private Category category;
}
