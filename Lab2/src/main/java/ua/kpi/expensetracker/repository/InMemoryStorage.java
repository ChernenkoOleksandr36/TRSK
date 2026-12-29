package ua.kpi.expensetracker.repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;
import ua.kpi.expensetracker.model.Category;
import ua.kpi.expensetracker.model.Record;
import ua.kpi.expensetracker.model.User;

@Repository
public class InMemoryStorage {

    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final Map<Long, Category> categories = new ConcurrentHashMap<>();
    private final Map<Long, Record> records = new ConcurrentHashMap<>();

    private final AtomicLong userIdSeq = new AtomicLong(1);
    private final AtomicLong categoryIdSeq = new AtomicLong(1);
    private final AtomicLong recordIdSeq = new AtomicLong(1);

    // --- Users ---

    public List<User> findAllUsers() {
        return new ArrayList<>(users.values());
    }

    public Optional<User> findUserById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    public User saveUser(String name) {
        Long id = userIdSeq.getAndIncrement();
        User user = new User(id, name);
        users.put(id, user);
        return user;
    }

    public boolean deleteUser(Long id) {
        return users.remove(id) != null;
    }

    // --- Categories ---

    public List<Category> findAllCategories() {
        return new ArrayList<>(categories.values());
    }

    public Optional<Category> findCategoryById(Long id) {
        return Optional.ofNullable(categories.get(id));
    }

    public Category saveCategory(String name) {
        Long id = categoryIdSeq.getAndIncrement();
        Category category = new Category(id, name);
        categories.put(id, category);
        return category;
    }

    public boolean deleteCategory(Long id) {
        return categories.remove(id) != null;
    }

    // --- Records ---

    public Optional<Record> findRecordById(Long id) {
        return Optional.ofNullable(records.get(id));
    }

    public List<Record> findRecordsByFilter(Long userId, Long categoryId) {
        return records.values().stream()
                .filter(r -> userId == null || r.userId().equals(userId))
                .filter(r -> categoryId == null || r.categoryId().equals(categoryId))
                .toList();
    }

    public Record saveRecord(Long userId, Long categoryId, BigDecimal amount) {
        Long id = recordIdSeq.getAndIncrement();
        Record record = new Record(
                id,
                userId,
                categoryId,
                Instant.now().toString(),
                amount
        );
        records.put(id, record);
        return record;
    }

    public boolean deleteRecord(Long id) {
        return records.remove(id) != null;
    }
}