package com.itmentorcommunityplatform.profileservice.domain.type;

import lombok.Getter;

import java.util.Arrays;
import java.util.Optional;

/**
 * Enumeration of all allowed profile parameters (details)
 * that can be persisted in the system.
 * <p>
 * Used to determine the parameter type and look up a constant by its
 * {@code detailName} via the static {@link #fromName(String)} method.
 * <p>
 * The {@code detailName} must match the corresponding key in the incoming JSON.
 */
@Getter
public enum ProfileDetailType {

    GITHUB_PROFILE_URL("github_profile_url"),

    TELEGRAM_URL("telegram_url"),

    FIRST_NAME("first_name"),

    LAST_NAME("last_name");

    private final String detailName;

    ProfileDetailType(String detailName) {
        this.detailName = detailName;
    }

    /**
     * Returns an {@link Optional} containing the matching {@link ProfileDetailType}
     * for the given string {@code detailName}.
     *
     * @param searchingName the name of the parameter to look up
     * @return an {@link Optional} with the matching {@link ProfileDetailType},
     *         or {@link Optional#empty()} if no match is found
     */
    public static Optional<ProfileDetailType> fromName(String searchingName) {
        return Arrays.stream(values())
                .filter(type -> type.detailName.equals(searchingName))
                .findFirst();
    }
}
