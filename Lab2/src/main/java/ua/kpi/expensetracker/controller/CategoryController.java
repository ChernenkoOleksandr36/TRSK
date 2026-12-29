package ua.kpi.expensetracker.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.kpi.expensetracker.dto.CreateCategoryRequest;
import ua.kpi.expensetracker.dto.ErrorResponse;
import ua.kpi.expensetracker.model.Category;
import ua.kpi.expensetracker.repository.InMemoryStorage;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private final InMemoryStorage storage;

    public CategoryController(InMemoryStorage storage) {
        this.storage = storage;
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(storage.findAllCategories());
    }

    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CreateCategoryRequest request) {
        if (request == null || request.name() == null || request.name().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("invalid_request", "Field 'name' is required"));
        }
        Category created = storage.saveCategory(request.name().trim());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long categoryId) {
        if (!storage.deleteCategory(categoryId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "Category not found"));
        }
        return ResponseEntity.noContent().build();
    }
}