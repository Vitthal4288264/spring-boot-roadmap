package com.springboot.intermediate.repository;

import com.springboot.intermediate.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * User repository interface demonstrating JPA repository patterns
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find user by username - used for authentication
     */
    Optional<User> findByUsername(String username);

    /**
     * Find user by email
     */
    Optional<User> findByEmail(String email);

    /**
     * Check if username exists
     */
    boolean existsByUsername(String username);

    /**
     * Check if email exists
     */
    boolean existsByEmail(String email);

    /**
     * Custom query to find users by role using JPQL
     */
    @Query("SELECT u FROM User u WHERE u.role = :role AND u.enabled = true")
    java.util.List<User> findActiveUsersByRole(@Param("role") com.springboot.intermediate.entity.Role role);

    /**
     * Native query example
     */
    @Query(value = "SELECT * FROM users WHERE first_name LIKE %:name% OR last_name LIKE %:name%", nativeQuery = true)
    java.util.List<User> findByNameContaining(@Param("name") String name);
}