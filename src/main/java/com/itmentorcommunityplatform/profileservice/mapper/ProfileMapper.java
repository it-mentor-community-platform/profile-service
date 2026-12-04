package com.itmentorcommunityplatform.profileservice.mapper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itmentorcommunityplatform.profileservice.domain.Achievement;
import com.itmentorcommunityplatform.profileservice.domain.ProfileDetail;
import com.itmentorcommunityplatform.profileservice.dto.request.ProfileUpdateRequestDto;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileAchievementsResponseDto;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileDetailsResponseDto;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileWithAchievementsResponseDto;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileWithTelegramIdResponseDto;
import org.mapstruct.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ObjectMapper MAPPER = new ObjectMapper();

    ProfileWithAchievementsResponseDto mapToProfileWithAchievementsDto(Set<ProfileDetail> details, List<Achievement> achievements);

    ProfileWithTelegramIdResponseDto mapToProfileWithTelegramIdDto(Long telegramUserId, Set<ProfileDetail> details);

    List<ProfileAchievementsResponseDto> mapToProfileAchievementsDtoList(List<Achievement> achievements);

    default ProfileDetailsResponseDto mapToProfileDetailsDto(Set<ProfileDetail> details) {

        HashMap<String, Object> map = new HashMap<>();

        details.forEach(detail -> map.put(detail.getDetailName(), detail.getDetailValue()));

        return new ProfileDetailsResponseDto(map);
    }

    default Map<String, String> mapToProfileDetails(ProfileUpdateRequestDto dto) {
        Map<String, String> details = MAPPER.convertValue(dto, new TypeReference<Map<String, String>>() {});
        details.computeIfPresent("first_name", (key, value) -> value.strip());
        return details;
    }
}
