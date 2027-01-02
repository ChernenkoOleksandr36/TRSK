package ua.kpi.expensetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank(message = "Field 'name' is required")
        @Size(max = 100, message = "Field 'name' must be at most 100 characters")
        String name
) {
}