package com.deliveryhub.user.userservice.service;

import com.deliveryhub.user.userservice.dto.request.AddAddressRequest;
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
    public AddressResponse add (AddAddressRequest dto){

        if (dto.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Vous devez être authentifié.");
        }

        Address saved = addressRepository.save(Address.builder()
                .label(dto.getLabel())
                .street(dto.getStreet())
                .city(dto.getCity())
                .postalCode(dto.getPostal_code())
                .latitude(dto.getLatitude())
                .longitude(dto.getLongitude())
                .isDefault(dto.getIs_default())
                .userId(dto.getUserId())
                .build());

        return toResponse(saved);
    }

    private AddressResponse toResponse(Address a) {
        return new AddressResponse(a);
    }

}
