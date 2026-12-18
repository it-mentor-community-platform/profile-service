package com.itmentorcommunityplatform.profileservice.dto.external;

import com.itmentorcommunityplatform.profileservice.dto.response.ProfileInsertInternalResponse;

public record ProfileUpdateData(
        ProfileInsertInternalResponse profileDto,
        boolean isProfileWasExist
) {
}
