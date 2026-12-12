package com.deliveryhub.user.userservice.repository;

import com.deliveryhub.user.userservice.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address,Long> {

    List<Address> findByUserIdOrderByDefaultAddressDescCreatedAtDesc(Long userId);

    long countByUserId(Long userId);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Address a SET a.defaultAddress = false " +
            "WHERE a.userId = :userId AND a.defaultAddress = true")
    void clearDefault(@Param("userId") Long userId);

}
