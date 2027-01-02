package ua.kpi.expensetracker.controller;

import jakarta.validation.Valid;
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
import ua.kpi.expensetracker.dto.CategoryResponse;
import ua.kpi.expensetracker.dto.CreateCategoryRequest;
import ua.kpi.expensetracker.dto.ErrorResponse;
import ua.kpi.expensetracker.model.Category;
import ua.kpi.expensetracker.model.User;
import ua.kpi.expensetracker.repository.CategoryRepository;
import ua.kpi.expensetracker.repository.UserRepository;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CategoryController(
            CategoryRepository categoryRepository,
            UserRepository userRepository
    ) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<?> getCategories(
            @RequestParam(name = "user_id", required = false) Long userId
    ) {
        List<Category> categories;
        if (userId == null) {
            categories = categoryRepository.findByUserIsNull();
        } else {
            if (!userRepository.existsById(userId)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse("not_found", "User not found"));
            }
            categories = categoryRepository.findVisibleForUser(userId);
        }
        List<CategoryResponse> response = categories.stream()
                .map(CategoryResponse::from)
                .toList();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<?> createCategory(@Valid @RequestBody CreateCategoryRequest request) {
        User owner = null;
        if (request.userId() != null) {
            owner = userRepository.findById(request.userId()).orElse(null);
            if (owner == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse("not_found", "User not found"));
            }
        }
        Category created = categoryRepository.save(new Category(request.name().trim(), owner));
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoryResponse.from(created));
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "Category not found"));
        }
        categoryRepository.deleteById(categoryId);
        return ResponseEntity.noContent().build();
    }
}