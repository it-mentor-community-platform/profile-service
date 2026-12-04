package com.itmentorcommunityplatform.profileservice.dto.request;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.itmentorcommunityplatform.profileservice.exception.InvalidProfileUpdateException;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

@Schema(
        description = "Profile Update Request - any set of allowed fields",
        additionalProperties = Schema.AdditionalPropertiesValue.TRUE,
        example = """
                {
                  "github_profile_url": "https://github.com/johndoe",
                  "first_name": "Dmitry",
                  "last_name": "OxErr"
                }
                """
)
public record ProfileUpdateRequestDto(
        @Size(max = 64, message = "First name cannot be more than 64 characters")
        @JsonProperty("first_name")
        String firstName,

        @Size(max = 64, message = "Last name cannot be more than 64 characters")
        @JsonProperty("last_name")
        String lastName,

        @URL(
                protocol = "https",
                host = "github.com",
                message = "URL must be a valid GitHub https URL"
        )
        @JsonProperty("github_profile_url")
        String githubProfileUrl
) {
    @JsonAnySetter
    public void handleChangeTelegramUrl(String field, Object value) {
        if (field.equals("telegram_url")) {
            throw new InvalidProfileUpdateException("Modifying 'telegram_url' is not allowed");
        }
    }
}
