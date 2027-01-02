package ua.kpi.expensetracker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import ua.kpi.expensetracker.model.Category;

public record CategoryResponse(
        Long id,
        String name,
        @JsonProperty("user_id") Long userId,
        @JsonProperty("is_global") boolean isGlobal
) {

    public static CategoryResponse from(Category category) {
        Long ownerId = category.getUser() != null ? category.getUser().getId() : null;
        return new CategoryResponse(category.getId(), category.getName(), ownerId, ownerId == null);
    }
}