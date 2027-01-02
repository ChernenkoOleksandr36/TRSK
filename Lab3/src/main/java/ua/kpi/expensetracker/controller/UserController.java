package ua.kpi.expensetracker.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ua.kpi.expensetracker.dto.CreateUserRequest;
import ua.kpi.expensetracker.dto.ErrorResponse;
import ua.kpi.expensetracker.model.User;
import ua.kpi.expensetracker.repository.InMemoryStorage;

@RestController
public class UserController {

    private final InMemoryStorage storage;

    public UserController(InMemoryStorage storage) {
        this.storage = storage;
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(storage.findAllUsers());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserById(@PathVariable Long userId) {
        return storage.findUserById(userId)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse("not_found", "User not found")));
    }

    @PostMapping("/user")
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest request) {
        if (request == null || request.name() == null || request.name().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("invalid_request", "Field 'name' is required"));
        }
        User created = storage.saveUser(request.name().trim());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Long userId) {
        if (!storage.deleteUser(userId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("not_found", "User not found"));
        }
        return ResponseEntity.noContent().build();
    }
}