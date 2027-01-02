package ua.kpi.expensetracker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record CreateRecordRequest(
        @JsonProperty("user_id")
        @NotNull(message = "Field 'user_id' is required")
        @Positive(message = "Field 'user_id' must be positive")
        Long userId,
        @JsonProperty("category_id")
        @NotNull(message = "Field 'category_id' is required")
        @Positive(message = "Field 'category_id' must be positive")
        Long categoryId,
        @NotNull(message = "Field 'amount' is required")
        @DecimalMin(value = "0.01", message = "Field 'amount' must be at least 0.01")
        BigDecimal amount
) {
}