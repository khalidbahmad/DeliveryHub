package com.deliveryhub.user.userservice.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddAddressRequest {
    private String label;
    private String street;
    private String city;
    private String postal_code;
    private float latitude;
    private float longitude;
    private Boolean is_default;
    private long userId;
}
