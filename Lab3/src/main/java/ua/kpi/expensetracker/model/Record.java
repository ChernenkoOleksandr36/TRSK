package ua.kpi.expensetracker.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public record Record(
        Long id,
        @JsonProperty("user_id") Long userId,
        @JsonProperty("category_id") Long categoryId,
        @JsonProperty("created_at") String createdAt,
        BigDecimal amount
) {
}