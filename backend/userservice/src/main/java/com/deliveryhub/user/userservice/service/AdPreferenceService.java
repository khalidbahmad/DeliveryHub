package com.deliveryhub.user.userservice.service;

import com.deliveryhub.user.userservice.dto.request.UpdateAdPreferenceRequest;
import com.deliveryhub.user.userservice.dto.responce.AdPreferenceResponse;
import com.deliveryhub.user.userservice.entity.AdPreference;
import com.deliveryhub.user.userservice.repository.AdPreferenceRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdPreferenceService {

    private final AdPreferenceRepository repository;

    @Transactional
    public AdPreferenceResponse get(Long userId) {
        requireUser(userId);
        return toResponse(findOrCreate(userId));
    }

    @Transactional
    public AdPreferenceResponse update(Long userId, UpdateAdPreferenceRequest dto) {
        requireUser(userId);
        AdPreference pref = findOrCreate(userId);

        if (dto.getAdsEnabled() != null) {
            pref.setAds_enabled(dto.getAdsEnabled());
        }

        if (dto.getCategories() != null) {
            String csv = toCsv(dto.getCategories());
            if (csv.length() > 500) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Liste de catégories trop longue.");
            }
            pref.setAccepted_categories(csv);
        }

        return toResponse(pref);        // Hibernate saves at the end of the transaction
    }

    // If the profile has not been created yet (Kafka event late), create the defaults
    private AdPreference findOrCreate(Long userId) {
        return repository.findByUserId(userId)
                .orElseGet(() -> repository.save(AdPreference.builder().user_id(userId).build()));
    }

    private void requireUser(Long userId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Vous devez être authentifié.");
        }
    }

    // Normalise: trim, lowercase, remove duplicates and empty values
    private String toCsv(List<String> categories) {
        return categories.stream()
                .map(c -> c.trim().toLowerCase())
                .filter(c -> !c.isEmpty())
                .distinct()
                .collect(Collectors.joining(","));
    }

    private List<String> toList(String csv) {
        if (csv == null || csv.isBlank()) return List.of();
        return Arrays.asList(csv.split(","));
    }

    private AdPreferenceResponse toResponse(AdPreference p) {
        return new AdPreferenceResponse(
                p.getAds_enabled(),
                toList(p.getAccepted_categories()),
                p.getUpdatedAt()
        );
    }
}
