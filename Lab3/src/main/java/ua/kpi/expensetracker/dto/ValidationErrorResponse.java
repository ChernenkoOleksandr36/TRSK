package ua.kpi.expensetracker.dto;

import java.util.Map;

public record ValidationErrorResponse(String error, Map<String, String> details) {
}