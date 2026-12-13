package com.deliveryhub.user.userservice.service;

import com.deliveryhub.user.userservice.dto.request.AddAddressRequest;
import com.deliveryhub.user.userservice.dto.request.CreateProfileRequest;
import com.deliveryhub.user.userservice.dto.responce.AddressResponse;
import com.deliveryhub.user.userservice.entity.Address;
import com.deliveryhub.user.userservice.repository.AddressRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@AllArgsConstructor
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;

    @Transactional
    public AddressResponse add(Long userId, AddAddressRequest dto) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Vous devez être authentifié.");
        }

        Address saved = addressRepository.save(Address.builder()
                .userId(userId)
                .label(dto.getLabel())
                .street(dto.getStreet())
                .city(dto.getCity())
                .postalCode(dto.getPostalCode())
                .latitude(dto.getLatitude())
                .longitude(dto.getLongitude())
                .isDefault(dto.getIsDefault())
                .build());

        return toResponse(saved);
    }

    private AddressResponse toResponse(Address a) {
        return new AddressResponse(
                a.getId(),
                a.getLabel(),
                a.getStreet(),
                a.getCity(),
                a.getPostalCode(),
                a.getLatitude(),
                a.getLongitude(),
                a.getIsDefault(),
                a.getCreatedAt(),
                a.getUpdatedAt()
        );
    }

}
