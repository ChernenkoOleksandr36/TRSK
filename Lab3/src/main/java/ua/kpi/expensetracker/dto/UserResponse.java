package ua.kpi.expensetracker.dto;

import ua.kpi.expensetracker.model.User;

public record UserResponse(Long id, String name) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName());
    }
}