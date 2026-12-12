package com.deliveryhub.user.userservice.dto.responce;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddressResponse {
    private long id;
    private String label;
    private String street;
    private String city;
    private String postalCode;
    private float latitude;
    private float longitude;
    private Boolean isDefault;
    private long userId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
