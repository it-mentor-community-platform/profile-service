package com.itmentorcommunityplatform.profileservice.dto.external;

import com.itmentorcommunityplatform.profileservice.dto.response.ProfileInsertInternalResponseDto;

public record ProfileUpdateData(
        ProfileInsertInternalResponseDto profileDto,
        boolean isProfileWasExist
) {
}
