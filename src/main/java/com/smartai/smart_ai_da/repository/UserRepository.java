package com.smartai.smart_ai_da.repository;

import com.smartai.smart_ai_da.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    User findByEmail(String email);
}