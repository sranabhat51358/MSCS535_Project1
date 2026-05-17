package com.example.secureapp.repository;

import com.example.secureapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Data access repository for User entities.
 * Note: Method queries are translated into Parameterized SQL (PreparedStatements) under the hood,
 * which mathematically prevents SQL injection attacks.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
