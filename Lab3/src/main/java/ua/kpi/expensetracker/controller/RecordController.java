package ua.kpi.expensetracker.controller;

import jakarta.validation.Valid;
import java.time.Instant;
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
import ua.kpi.expensetracker.dto.RecordResponse;
import ua.kpi.expensetracker.model.Category;
import ua.kpi.expensetracker.model.Record;
import ua.kpi.expensetracker.model.User;
import ua.kpi.expensetracker.repository.CategoryRepository;
import ua.kpi.expensetracker.repository.RecordRepository;
import ua.kpi.expensetracker.repository.UserRepository;

@RestController
@RequestMapping("/record")
public class RecordController {

    private final RecordRepository recordRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public RecordController(
            RecordRepository recordRepository,
            UserRepository userRepository,
            CategoryRepository categoryRepository
    ) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/{recordId}")
    public ResponseEntity<?> getRecordById(@PathVariable Long recordId) {
        return recordRepository.findById(recordId)
                .<ResponseEntity<?>>map(r -> ResponseEntity.ok(RecordResponse.from(r)))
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
        List<Record> records;
        if (userId != null && categoryId != null) {
            records = recordRepository.findByUserIdAndCategoryId(userId, categoryId);
        } else if (userId != null) {
            records = recordRepository.findByUserId(userId);
        } else {
            records = recordRepository.findByCategoryId(categoryId);
        }
        List<RecordResponse> response = records.stream()
                .map(RecordResponse::from)
                .toList();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<?> createRecord(@Valid @RequestBody CreateRecordRequest request) {
        User user = userRepository.findById(request.userId()).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "User not found"));
        }
        Category category = categoryRepository.findById(request.categoryId()).orElse(null);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "Category not found"));
        }
        if (category.getUser() != null && !category.getUser().getId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ErrorResponse(
                    "forbidden_category",
                    "Cannot use a personal category belonging to another user"
            ));
        }
        Record created = recordRepository.save(
                new Record(user, category, Instant.now(), request.amount())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(RecordResponse.from(created));
    }

    @DeleteMapping("/{recordId}")
    public ResponseEntity<?> deleteRecord(@PathVariable Long recordId) {
        if (!recordRepository.existsById(recordId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "Record not found"));
        }
        recordRepository.deleteById(recordId);
        return ResponseEntity.noContent().build();
    }
}