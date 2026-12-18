package com.itmentorcommunityplatform.profileservice.mapper;

import com.itmentorcommunityplatform.profileservice.domain.Achievement;
import com.itmentorcommunityplatform.profileservice.domain.Profile;
import com.itmentorcommunityplatform.profileservice.domain.ProfileDetail;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileAchievementsResponse;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileDetailsResponse;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileWithAchievementsResponseDto;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileWithTelegramIdResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    @Mapping(target = "profileId", source = "profile.id")
    ProfileWithAchievementsResponseDto mapToProfileWithAchievementsDto(
            Profile profile,
            List<Achievement> achievements
    );

    ProfileWithTelegramIdResponseDto mapToProfileWithTelegramIdDto(Long telegramUserId, Set<ProfileDetail> details);

    List<ProfileAchievementsResponse> mapToProfileAchievementsDtoList(List<Achievement> achievements);

    default ProfileDetailsResponse mapToProfileDetailsDto(Set<ProfileDetail> details) {

        HashMap<String, Object> map = new HashMap<>();

        details.forEach(detail -> map.put(detail.getDetailName(), detail.getDetailValue()));

        return new ProfileDetailsResponse(map);
    }
}
