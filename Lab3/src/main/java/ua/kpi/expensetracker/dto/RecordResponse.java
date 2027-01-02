package ua.kpi.expensetracker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import ua.kpi.expensetracker.model.Record;

public record RecordResponse(
        Long id,
        @JsonProperty("user_id") Long userId,
        @JsonProperty("category_id") Long categoryId,
        @JsonProperty("created_at") String createdAt,
        BigDecimal amount
) {

    public static RecordResponse from(Record record) {
        return new RecordResponse(
                record.getId(),
                record.getUser().getId(),
                record.getCategory().getId(),
                record.getCreatedAt().toString(),
                record.getAmount()
        );
    }
}