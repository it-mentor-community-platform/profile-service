package com.itmentorcommunityplatform.profileservice.service;

import com.itmentorcommunityplatform.profileservice.domain.Profile;
import com.itmentorcommunityplatform.profileservice.domain.ProfileDetail;
import com.itmentorcommunityplatform.profileservice.domain.type.ProfileDetailType;
import com.itmentorcommunityplatform.profileservice.dto.AchievementData;
import com.itmentorcommunityplatform.profileservice.dto.event.UserAuthenticatedEvent;
import com.itmentorcommunityplatform.profileservice.dto.event.UserCreatedEvent;
import com.itmentorcommunityplatform.profileservice.exception.ProfileNotFoundException;
import com.itmentorcommunityplatform.profileservice.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfilePersistenceService profilePersistenceService;

    @Transactional
    public void createOrUpdateProfile(UserCreatedEvent event) {
        if (event == null || event.getTelegramUserId() == null) {
            log.warn("Received empty event or null telegramUserId. Skipping.");
            return;
        }

        String firstNameKey = ProfileDetailType.FIRST_NAME.getDetailName();
        String lastNameKey = ProfileDetailType.LAST_NAME.getDetailName();
        String firstNameFromEvent = event.getFirstName();
        String lastNameFromEvent = event.getLastName();
        Long telegramUserId = event.getTelegramUserId();
        log.info("Attempting to create or update profile for telegramUserId {}", telegramUserId);

        Map<String, String> details = new HashMap<>();

        if (event.getTelegramUsername() != null && !event.getTelegramUsername().isBlank()) {
            details.put(ProfileDetailType.TELEGRAM_URL.getDetailName(), event.getTelegramUsername());
        }

        Optional<Profile> maybeProfile = profileRepository.findByTelegramUserId(telegramUserId);

        if (maybeProfile.isPresent()) {
            log.info("Profile for telegramUserId: {} exists. Updating details.", telegramUserId);
            Set<ProfileDetail> profileDetails = maybeProfile.get().getDetails();

            if (profileDetails.isEmpty()) {

                if (firstNameFromEvent != null && !firstNameFromEvent.isBlank()) {
                    details.put(firstNameKey, firstNameFromEvent);
                }
                if (lastNameFromEvent != null && !lastNameFromEvent.isBlank()) {
                    details.put(lastNameKey, lastNameFromEvent);
                }
            } else {
                Map<String, String> nameValue = new HashMap<>();

                for (ProfileDetail detail : profileDetails) {
                    nameValue.put(detail.getDetailName(), detail.getDetailValue());
                }

                if (nameValue.get(firstNameKey) == null || nameValue.get(firstNameKey).isBlank()) {
                    details.put(firstNameKey, firstNameFromEvent);
                }

                if (nameValue.get(lastNameKey) == null || nameValue.get(lastNameKey).isBlank()) {
                    details.put(lastNameKey, lastNameFromEvent);
                }
            }
            profilePersistenceService.updateProfile(maybeProfile.get(), details);
        } else {
            log.info("Creating new profile for telegramUserId: {}", telegramUserId);

            if (firstNameFromEvent != null && !firstNameFromEvent.isBlank()) {
                details.put(firstNameKey, firstNameFromEvent);
            }
            if (lastNameFromEvent != null && !lastNameFromEvent.isBlank()) {
                details.put(lastNameKey, lastNameFromEvent);
            }

            Profile profile = profilePersistenceService.createProfile(telegramUserId, details);

            log.info("Successfully created profile with telegramUserId: {}", profile.getTelegramUserId());
        }
    }

    @Transactional
    public void upsertProfile(UserAuthenticatedEvent event) {
        if (event == null || event.getTelegramUserId() == null) {
            log.warn("Received empty event or null telegramUserId. Skipping.");
            return;
        }

        Long telegramUserId = event.getTelegramUserId();
        log.info("Attempting to update profile for telegramUserId: {}", telegramUserId);

        Optional<Profile> existingProfile = profileRepository.findByTelegramUserId(telegramUserId);
        if (existingProfile.isEmpty()) {
            log.warn("Profile for telegramUserId: {} not found. Skipping.", telegramUserId);
            return;
        }

        Map<String, String> newDetails = new HashMap<>();

        if (event.getTelegramUsername() != null && !event.getTelegramUsername().isBlank()) {
            newDetails.put(ProfileDetailType.TELEGRAM_URL.getDetailName(), "https://t.me/" + event.getTelegramUsername());
        }
        if (newDetails.isEmpty()) {
            log.info("No details provided. Nothing to update for telegramUserId: {}", telegramUserId);
            return;
        }

        profilePersistenceService.updateProfile(existingProfile.get(), newDetails);

        log.info("Profile details processed for telegramUserId: {}", telegramUserId);
    }

    @Transactional(readOnly = true)
    public Optional<Profile> getProfileForEvent(AchievementData event) {
        if (event == null || event.telegramUserId() == null) {
            log.warn("Received empty event or null author ID");
            return Optional.empty();
        }

        Long telegramUserId = event.telegramUserId();

        Optional<Profile> maybeProfile = profileRepository.findByTelegramUserId(telegramUserId);

        if (maybeProfile.isEmpty()) {
            log.warn("Profile not found for telegramUserId {}", telegramUserId);
            return Optional.empty();
        }

        return maybeProfile;
    }

    @Transactional(readOnly = true)
    public Profile getProfileByTelegramIdOrThrow(Long telegramUserId) {
        return profileRepository.findByTelegramUserId(telegramUserId)
                .orElseThrow(() -> {
                    log.warn("Profile not found for telegramUserId: {}", telegramUserId);
                    return new ProfileNotFoundException("Profile not found");
                });
    }
}