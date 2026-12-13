package com.deliveryhub.user.userservice.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAdPreferenceRequest {

    private Boolean adsEnabled;
    private List<String> categories;
}