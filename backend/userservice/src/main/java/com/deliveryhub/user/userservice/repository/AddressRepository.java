package com.deliveryhub.user.userservice.repository;

import com.deliveryhub.user.userservice.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Long> {
}
