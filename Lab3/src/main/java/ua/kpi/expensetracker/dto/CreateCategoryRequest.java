package ua.kpi.expensetracker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateCategoryRequest(
        @NotBlank(message = "Field 'name' is required")
        @Size(max = 100, message = "Field 'name' must be at most 100 characters")
        String name,
        @JsonProperty("user_id")
        @Positive(message = "Field 'user_id' must be positive")
        Long userId
) {
}