package com.deliveryhub.user.userservice.service;

import com.deliveryhub.user.userservice.dto.request.AddAddressRequest;
import com.deliveryhub.user.userservice.dto.request.CreateProfileRequest;
import com.deliveryhub.user.userservice.dto.request.UpdateAddressRequest;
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
    public AddressResponse create(Long userId, AddAddressRequest dto) {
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

    @Transactional
    public AddressResponse update(Long userId, Long addressId, UpdateAddressRequest dto) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Vous devez être authentifié.");
        }

        boolean wantsDefault = Boolean.TRUE.equals(dto.getIsDefault());

        // Before loading the address (clearAutomatically empties Hibernate's memory)
        if (wantsDefault) {
            addressRepository.clearDefault(userId);
        }

        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Adresse introuvable."));

        // A null value keeps the old value
        if (dto.getLabel() != null)      address.setLabel(dto.getLabel());
        if (dto.getStreet() != null)     address.setStreet(dto.getStreet());
        if (dto.getCity() != null)       address.setCity(dto.getCity());
        if (dto.getPostalCode() != null) address.setPostalCode(dto.getPostalCode());
        if (dto.getLatitude() != null)   address.setLatitude(dto.getLatitude());
        if (dto.getLongitude() != null)  address.setLongitude(dto.getLongitude());
        if (wantsDefault)                address.setIsDefault(true);

        return toResponse(address);
    }

    @Transactional
    public void delete(Long userId, Long addressId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Vous devez être authentifié.");
        }

        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Adresse introuvable."));

        boolean wasDefault = Boolean.TRUE.equals(address.getIsDefault());

        addressRepository.delete(address);

        // If the default address is gone, the most recent remaining one takes over
        if (wasDefault) {
            addressRepository.findFirstByUserIdAndIdNotOrderByCreatedAtDesc(userId, addressId)
                    .ifPresent(next -> next.setIsDefault(true));
        }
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
