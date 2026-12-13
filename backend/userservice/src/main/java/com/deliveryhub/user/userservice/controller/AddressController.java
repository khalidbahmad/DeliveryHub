package com.deliveryhub.user.userservice.controller;

import com.deliveryhub.user.userservice.dto.request.AddAddressRequest;
import com.deliveryhub.user.userservice.dto.request.CreateProfileRequest;
import com.deliveryhub.user.userservice.dto.request.UpdateAddressRequest;
import com.deliveryhub.user.userservice.dto.responce.AddressResponse;
import com.deliveryhub.user.userservice.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("address")
@RequiredArgsConstructor
public class AddressController {
    final AddressService addressService;

    @GetMapping("/add")
    public ResponseEntity<AddressResponse> addAddress(@RequestBody AddAddressRequest dto) {
        return ResponseEntity.status(HttpStatus.OK).body(addressService.add(dto.getUserId(), dto));
    }

    @GetMapping("/update")
    public ResponseEntity<AddressResponse> updateAddress(@RequestBody UpdateAddressRequest dto) {

    }
}
