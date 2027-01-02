package ua.kpi.expensetracker.controller;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ua.kpi.expensetracker.dto.CreateRecordRequest;
import ua.kpi.expensetracker.dto.ErrorResponse;
import ua.kpi.expensetracker.model.Record;
import ua.kpi.expensetracker.repository.InMemoryStorage;

@RestController
@RequestMapping("/record")
public class RecordController {

    private final InMemoryStorage storage;

    public RecordController(InMemoryStorage storage) {
        this.storage = storage;
    }

    @GetMapping("/{recordId}")
    public ResponseEntity<?> getRecordById(@PathVariable Long recordId) {
        return storage.findRecordById(recordId)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse("not_found", "Record not found")));
    }

    @GetMapping
    public ResponseEntity<?> getRecords(
            @RequestParam(name = "user_id", required = false) Long userId,
            @RequestParam(name = "category_id", required = false) Long categoryId
    ) {
        if (userId == null && categoryId == null) {
            ErrorResponse error = new ErrorResponse(
                    "invalid_request",
                    "At least one query parameter ('user_id' or 'category_id') is required for filtration"
            );
            return ResponseEntity.badRequest().body(error);
        }
        List<Record> result = storage.findRecordsByFilter(userId, categoryId);
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<?> createRecord(@RequestBody CreateRecordRequest request) {
        if (request == null || request.userId() == null || request.categoryId() == null
                || request.amount() == null || request.amount().compareTo(BigDecimal.ZERO) <= 0) {
            return ResponseEntity.badRequest().body(new ErrorResponse(
                    "invalid_request",
                    "Fields 'user_id', 'category_id', and positive 'amount' are required"
            ));
        }
        if (storage.findUserById(request.userId()).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "User not found"));
        }
        if (storage.findCategoryById(request.categoryId()).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "Category not found"));
        }
        Record created = storage.saveRecord(
                request.userId(),
                request.categoryId(),
                request.amount()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{recordId}")
    public ResponseEntity<?> deleteRecord(@PathVariable Long recordId) {
        if (!storage.deleteRecord(recordId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "Record not found"));
        }
        return ResponseEntity.noContent().build();
    }
}