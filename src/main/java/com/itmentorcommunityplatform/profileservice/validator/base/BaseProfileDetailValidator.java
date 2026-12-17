package com.itmentorcommunityplatform.profileservice.validator.base;

import com.itmentorcommunityplatform.profileservice.domain.type.ProfileDetailType;
import com.itmentorcommunityplatform.profileservice.exception.ValidationException;
import org.springframework.stereotype.Component;

/**
 * Base validator for performing common validation checks across all
 * parameter types defined in {@link ProfileDetailType}.
 * <p>
 * For example, enforcing a maximum parameter value length of 255 characters.
 */
@Component
public class BaseProfileDetailValidator {
    /**
     * Validates the given parameter value against common validation rules.
     *
     * @param detailName the name of the parameter being validated
     * @param value      the value of the parameter to validate
     * @throws ValidationException if the parameter fails validation
     */
    public void validate(String detailName, String value) {

        if (value.length() > 255) {
            throw new ValidationException("Value of '" + detailName + "' exceeds max length 255");
        }
    }
}
