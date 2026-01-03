package com.expense_tracker.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.expense_tracker.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    // Custom query method magic
    Optional<User> findByUsername(String username);
}