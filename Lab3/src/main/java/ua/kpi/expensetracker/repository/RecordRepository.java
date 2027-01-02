package ua.kpi.expensetracker.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ua.kpi.expensetracker.model.Record;

public interface RecordRepository extends JpaRepository<Record, Long> {

    List<Record> findByUserId(Long userId);

    List<Record> findByCategoryId(Long categoryId);

    List<Record> findByUserIdAndCategoryId(Long userId, Long categoryId);
}