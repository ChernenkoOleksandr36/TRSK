package ua.kpi.expensetracker.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ua.kpi.expensetracker.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByUserIsNull();

    @Query("SELECT c FROM Category c WHERE c.user IS NULL OR c.user.id = :userId")
    List<Category> findVisibleForUser(@Param("userId") Long userId);
}