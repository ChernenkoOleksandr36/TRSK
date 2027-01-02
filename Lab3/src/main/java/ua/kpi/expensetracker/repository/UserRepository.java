package ua.kpi.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.kpi.expensetracker.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}