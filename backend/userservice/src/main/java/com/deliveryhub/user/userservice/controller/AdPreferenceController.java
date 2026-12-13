package com.deliveryhub.user.userservice.controller;


import com.deliveryhub.user.userservice.dto.request.UpdateAdPreferenceRequest;
import com.deliveryhub.user.userservice.dto.responce.AdPreferenceResponse;
import com.deliveryhub.user.userservice.service.AdPreferenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/me/ad-preferences")
@RequiredArgsConstructor
public class AdPreferenceController {
    private final AdPreferenceService adPreferenceService;

    @GetMapping
    public ResponseEntity<
            AdPreferenceResponse> get(@RequestHeader("X-User-Id") Long userId) {
        return ResponseEntity.ok(adPreferenceService.get(userId));
    }

    @PutMapping
    public ResponseEntity<AdPreferenceResponse> update(@RequestHeader("X-User-Id") Long userId,
                                                       @RequestBody UpdateAdPreferenceRequest dto) {
        return ResponseEntity.ok(adPreferenceService.update(userId, dto));
    }
}
