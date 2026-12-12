package com.deliveryhub.user.userservice.controller;

import com.deliveryhub.user.userservice.dto.request.CreateProfileRequest;
import com.deliveryhub.user.userservice.dto.request.ProfileRequest;
import com.deliveryhub.user.userservice.dto.request.UpdateProfileRequest;
import com.deliveryhub.user.userservice.dto.responce.ProfileResponse;
import com.deliveryhub.user.userservice.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class ProfileController {
    final ProfileService profileService;

    @GetMapping("/me")
    public ResponseEntity<ProfileResponse> me(@RequestBody ProfileRequest dto){
        return ResponseEntity.status(HttpStatus.OK).body(profileService.me(dto));
    }

    @PutMapping("/update-profile")
    public ResponseEntity<ProfileResponse> updateProfile(@RequestBody UpdateProfileRequest dto){
        return ResponseEntity.status(HttpStatus.OK).body(profileService.update(dto));
    }

    @PostMapping("/create-profile")
    public ResponseEntity<ProfileResponse> createProfile(@RequestBody CreateProfileRequest dto){
        return ResponseEntity.status(HttpStatus.OK).body(profileService.create(dto));
    }


}
