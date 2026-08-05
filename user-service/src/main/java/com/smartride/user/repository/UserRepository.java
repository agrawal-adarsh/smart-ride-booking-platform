package com.smartride.user.repository;

import com.smartride.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Check if email already exists.
     */
    boolean existsByEmail(String email);

    /**
     * Check if mobile number already exists.
     */
    boolean existsByMobileNumber(String mobileNumber);

    /**
     * Find user by email.
     */
    Optional<User> findByEmail(String email);

    /**
     * Find user by mobile number.
     */
    Optional<User> findByMobileNumber(String mobileNumber);

}