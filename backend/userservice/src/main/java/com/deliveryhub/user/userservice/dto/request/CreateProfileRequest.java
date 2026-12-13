package com.deliveryhub.user.userservice.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateProfileRequest {
    private String phone;
    private String avatarUrl;
    private LocalDate birthDate;
    private Long userId;
}
