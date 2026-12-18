package com.itmentorcommunityplatform.profileservice.controller;

import com.itmentorcommunityplatform.profileservice.docs.GetCurrentProfileDocs;
import com.itmentorcommunityplatform.profileservice.docs.GetUserProfileByIdDocs;
import com.itmentorcommunityplatform.profileservice.docs.UpdateCurrentProfileDocs;
import com.itmentorcommunityplatform.profileservice.dto.request.ProfileUpdateRequest;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileWithAchievementsResponse;
import com.itmentorcommunityplatform.profileservice.exception.AccessDeniedException;
import com.itmentorcommunityplatform.profileservice.service.CurrentProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/profile/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final CurrentProfileService currentProfileService;

    @GetMapping
    @GetCurrentProfileDocs
    public ResponseEntity<ProfileWithAchievementsResponse> getCurrentProfile(
            @RequestHeader("X-Telegram-User-Id") Long telegramUserId
    ) {
        ProfileWithAchievementsResponse profileWithAchievementsResponse = currentProfileService.getCurrentUserProfile(telegramUserId);
        return ResponseEntity.ok(profileWithAchievementsResponse);
    }

    @PatchMapping
    @UpdateCurrentProfileDocs
    public ResponseEntity<ProfileWithAchievementsResponse> updateCurrentProfile(
            @RequestHeader("X-Telegram-User-Id") Long telegramUserId,
            @RequestHeader("X-Telegram-Username") Optional<String> telegramUsername,
            @Valid @RequestBody ProfileUpdateRequest dto) {

        if (dto.getDetails() != null && dto.getDetails().containsKey("telegram_url")) {
            throw new AccessDeniedException("invalid telegram_url field in the body");
        }

        ProfileWithAchievementsResponse response = currentProfileService.updateCurrentProfile(telegramUserId, dto, telegramUsername.orElse(null));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @GetUserProfileByIdDocs
    public ResponseEntity<ProfileWithAchievementsResponse> getUserProfile(@PathVariable("id") Long profileId) {
        ProfileWithAchievementsResponse userProfile = currentProfileService.getUserProfile(profileId);
        return ResponseEntity.ok(userProfile);
    }
}