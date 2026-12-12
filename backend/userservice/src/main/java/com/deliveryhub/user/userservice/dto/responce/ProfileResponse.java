package com.deliveryhub.user.userservice.dto.responce;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProfileResponse {
    private Long userId;
    private String phone;
    private String avatarUrl;
    private LocalDate birthDate;
}
