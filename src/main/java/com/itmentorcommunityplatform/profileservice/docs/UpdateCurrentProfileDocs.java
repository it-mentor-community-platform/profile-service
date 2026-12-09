package com.itmentorcommunityplatform.profileservice.docs;


import com.itmentorcommunityplatform.profileservice.dto.request.ProfileUpdateRequestDto;
import com.itmentorcommunityplatform.profileservice.dto.response.ProfileWithAchievementsResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
        summary = "Update profile of current user",
        description = """
                Update current user's profile.
                Requires header `X-Telegram-User-Id`.
                
                ### Example request body
                ```json
                {
                  "github_profile_url": "https://github.com/johndoe",
                  "first_name": "Dmitry",
                  "last_name": "OxErr"
                }
                ```
                """,
        requestBody = @RequestBody(
                required = true,
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ProfileUpdateRequestDto.class),
                        examples = @ExampleObject(
                                name = "Profile update example",
                                value = """
                                        {
                                          "github_profile_url": "https://github.com/johndoe",
                                          "first_name": "Dmitry",
                                          "last_name": "OxErr"
                                        }
                                        """
                        )
                )
        )
)
@ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Profile updated successfully. Returns full profile state.",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(
                                implementation = ProfileWithAchievementsResponseDto.class,
                                example = """
                                        {
                                          "profile_id": 1,
                                          "telegram_user_id": 1,
                                          "details": {
                                            "github_profile_url": "https://github.com/zhukov",
                                            "telegram_url": "https://t.me/zhukov",
                                            "last_name": "Zhukov",
                                            "first_name": "Sergey"
                                          },
                                          "achievements": [
                                            {
                                              "type": "SPRINTER",
                                              "earned_timestamp": 711213212
                                            }
                                          ]
                                        }
                                        """)
                )
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Validation error. Example: empty JSON object.",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(
                                example = "{\"message\":\"Profile details should not be empty\"}"
                        )
                )
        ),
        @ApiResponse(
                responseCode = "401",
                description = "Required X-Telegram-User-Id header is missing",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(
                                example = "{\"message\":\"Unauthorized\"}"
                        )
                )
        ),
        @ApiResponse(
                responseCode = "403",
                description = "Attempt to modify protected field 'telegram_url'",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(
                                example = "{\"message\":\"invalid telegram_url field in the body\"}"
                        )
                )
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Profile for the current user does not exist",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(
                                example = "{\"message\":\"Profile not found\"}"
                        )
                )
        ),
        @ApiResponse(
                responseCode = "409",
                description = "Github profile link already assigned to another profile",
                content = @Content(schema = @Schema(example = "{\"message\":\"This link already assigned to another profile\"}"))
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(
                                example = "{\"message\":\"Internal server error\"}"
                        )
                )
        )
})
public @interface UpdateCurrentProfileDocs {
}
