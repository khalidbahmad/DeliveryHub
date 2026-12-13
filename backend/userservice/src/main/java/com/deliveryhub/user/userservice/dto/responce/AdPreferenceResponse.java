package com.deliveryhub.user.userservice.dto.responce;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdPreferenceResponse {
    private Boolean adsEnabled;
    private List<String> categories;
    private LocalDateTime updatedAt;
}