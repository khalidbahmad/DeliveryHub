package com.deliveryhub.user.userservice.controller;

import com.deliveryhub.user.userservice.dto.request.AddAddressRequest;
import com.deliveryhub.user.userservice.dto.request.CreateProfileRequest;
import com.deliveryhub.user.userservice.dto.request.UpdateAddressRequest;
import com.deliveryhub.user.userservice.dto.responce.AddressResponse;
import com.deliveryhub.user.userservice.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("address")
@RequiredArgsConstructor
public class AddressController {
    final AddressService addressService;

    @GetMapping("/add")
    public ResponseEntity<AddressResponse> addAddress(@RequestBody AddAddressRequest dto) {
        return ResponseEntity.status(HttpStatus.OK).body(addressService.create(dto.getUserId(), dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AddressResponse> update(@RequestHeader("X-User-Id") Long userId,
                                                  @PathVariable Long id,
                                                  @RequestBody UpdateAddressRequest dto) {
        return ResponseEntity.ok(addressService.update(userId, id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@RequestHeader("X-User-Id") Long userId,
                                       @PathVariable Long id) {
        addressService.delete(userId, id);
        return ResponseEntity.noContent().build();
    }
}
