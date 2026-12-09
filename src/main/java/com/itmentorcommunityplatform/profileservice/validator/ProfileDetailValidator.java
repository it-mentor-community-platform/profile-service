package com.itmentorcommunityplatform.profileservice.validator;

import com.itmentorcommunityplatform.profileservice.domain.type.ProfileDetailType;
import com.itmentorcommunityplatform.profileservice.exception.ValidationException;

/**
 * Interface for implementing specific validators for various profile parameter types.
 * <p>
 * Implementations of this interface must be responsible for validating strictly
 * one specific profile parameter type, represented by {@link ProfileDetailType}.
 * <p>
 * To implement this interface:
 * <ol>
 *     <li>Add a new constant to the {@link ProfileDetailType} enum.</li>
 *     <li>Create a Spring {@code @Component} class implementing {@code ProfileDetailValidator}.</li>
 *     <li>Return the target parameter type in {@link #getSupportedProfileDetailType()}.</li>
 *     <li>Implement the validation logic in {@link #validate(String)}.</li>
 * </ol>
 *
 * @see ProfileDetailType
 */
public interface ProfileDetailValidator {
    /**
     * @return the {@link ProfileDetailType} that this validator handles
     */
    ProfileDetailType getSupportedProfileDetailType();

    /**
     * Validates the given parameter value according to the rules for the supported parameter type.
     *
     * @param value the parameter value to validate
     * @throws ValidationException if the parameter fails validation
     */
    void validate(String value);
}
