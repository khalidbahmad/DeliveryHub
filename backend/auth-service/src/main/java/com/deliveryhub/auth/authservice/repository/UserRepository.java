package com.deliveryhub.auth.authservice.repository;

import com.deliveryhub.auth.authservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

    @Override
    Optional<User> findById(Long aLong);
}
