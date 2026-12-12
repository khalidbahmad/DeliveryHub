package com.deliveryhub.user.userservice.repository;

import com.deliveryhub.user.userservice.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
