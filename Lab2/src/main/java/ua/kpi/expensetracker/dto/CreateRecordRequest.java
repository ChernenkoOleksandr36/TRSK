package ua.kpi.expensetracker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public record CreateRecordRequest(
        @JsonProperty("user_id") Long userId,
        @JsonProperty("category_id") Long categoryId,
        BigDecimal amount
) {
}