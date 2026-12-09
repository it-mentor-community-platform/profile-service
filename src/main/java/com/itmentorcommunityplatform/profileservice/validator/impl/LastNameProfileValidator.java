package com.itmentorcommunityplatform.profileservice.validator.impl;

import com.itmentorcommunityplatform.profileservice.domain.type.ProfileDetailType;
import com.itmentorcommunityplatform.profileservice.exception.ValidationException;
import com.itmentorcommunityplatform.profileservice.validator.ProfileDetailValidator;
import org.springframework.stereotype.Component;

@Component
public class LastNameProfileValidator implements ProfileDetailValidator {

    @Override
    public ProfileDetailType getSupportedProfileDetailType() {
        return ProfileDetailType.LAST_NAME;
    }

    @Override
    public void validate(String value) {
        if (value.length() > 64) {
            throw new ValidationException("Profile last name is incorrect");
        }
    }
}
