package com.deliveryhub.user.userservice.service;

import com.deliveryhub.user.userservice.dto.request.CreateProfileRequest;
import com.deliveryhub.user.userservice.dto.request.ProfileRequest;
import com.deliveryhub.user.userservice.dto.request.UpdateProfileRequest;
import com.deliveryhub.user.userservice.dto.responce.ProfileResponse;
import com.deliveryhub.user.userservice.entity.Profile;
import com.deliveryhub.user.userservice.repository.ProfileRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

@Service
@AllArgsConstructor
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;

    @Transactional
    public ProfileResponse me(ProfileRequest dto) {
        if (dto.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Vous devez être authentifié.");
        }

        Profile profile = profileRepository.findByUserId(dto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profil introuvable."));

        return toResponse(profile);
    }

    @Transactional
    public ProfileResponse create(CreateProfileRequest dto) {
        if (profileRepository.findByUserId(dto.getUserId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Le profil existe déjà.");
        }

        Profile profile = Profile.builder()
                .userId(dto.getUserId())
                .phone(dto.getPhone())
                .avatarUrl(dto.getAvatarUrl())
                .birthDate(dto.getBirthDate())
                .build();

        Profile saved = profileRepository.save(profile);

        return toResponse(saved);
    }

    @Transactional
    public ProfileResponse update(UpdateProfileRequest dto) {
        Profile profile = profileRepository.findByUserId(dto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profil introuvable."));

        profile.setPhone(dto.getPhone());
        profile.setAvatarUrl(dto.getAvatarUrl());
        profile.setBirthDate(dto.getBirthDate());

        return toResponse(profileRepository.save(profile));
    }

    private ProfileResponse toResponse(Profile p) {
        return new ProfileResponse(p.getUserId(), p.getPhone(), p.getAvatarUrl(), p.getBirthDate());
    }
}
