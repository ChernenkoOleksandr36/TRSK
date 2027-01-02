package ua.kpi.expensetracker.dto;

public record ReadinessResponse(String status, String database, String timestamp) {
}