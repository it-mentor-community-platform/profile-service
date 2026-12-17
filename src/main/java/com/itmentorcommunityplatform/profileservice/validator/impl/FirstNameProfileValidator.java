package com.itmentorcommunityplatform.profileservice.validator.impl;

import com.itmentorcommunityplatform.profileservice.domain.type.ProfileDetailType;
import com.itmentorcommunityplatform.profileservice.exception.ValidationException;
import com.itmentorcommunityplatform.profileservice.validator.ProfileDetailValidator;
import org.springframework.stereotype.Component;

@Component
public class FirstNameProfileValidator implements ProfileDetailValidator {

    @Override
    public ProfileDetailType getSupportedProfileDetailType() {
        return ProfileDetailType.FIRST_NAME;
    }

    @Override
    public void validate(String value) {
        if (value.isBlank() || value.strip().length() > 64) {
            throw new ValidationException("Profile first name is incorrect");
        }
    }
}
