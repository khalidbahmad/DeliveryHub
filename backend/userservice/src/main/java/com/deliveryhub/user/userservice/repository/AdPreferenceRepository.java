package com.deliveryhub.user.userservice.repository;

import com.deliveryhub.user.userservice.entity.AdPreference;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdPreferenceRepository extends JpaRepository<AdPreference,Long> {
    Optional<AdPreference> findByUserId(Long userId);
}
