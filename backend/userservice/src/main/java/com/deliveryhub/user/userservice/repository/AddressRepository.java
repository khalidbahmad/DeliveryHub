package com.deliveryhub.user.userservice.repository;

import com.deliveryhub.user.userservice.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address,Long> {
        Optional<Address> findByIdAndUserId(Long id, Long userId);

        long countByUserId(Long userId);

        Optional<Address> findFirstByUserIdAndIdNotOrderByCreatedAtDesc(Long userId, Long id);

        @Modifying(clearAutomatically = true)
        @Query("UPDATE Address a SET a.isDefault = false WHERE a.userId = :userId AND a.isDefault = true")
        void clearDefault(@Param("userId") Long userId);


}
