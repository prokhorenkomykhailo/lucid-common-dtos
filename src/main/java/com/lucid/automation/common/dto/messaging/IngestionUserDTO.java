package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Universal user DTO for all ingestion platforms (Slack, Gmail, etc.).
 * Combines fields from SlackUserDTO and GmailUserDTO into a single unified structure.
 *
 * Platform-specific fields are nullable and only populated based on the source platform.
 * Common fields (email, displayName, avatarUrl) are standardized across all platforms.
 *
 * @author vudu
 * @since 2025-10-02 - Created unified user DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Universal user information for all platforms (Slack, Gmail)")
public class IngestionUserDTO {

    // ==================== Common Fields (All Platforms) ====================

    /**
     * Internal database ID (if persisted).
     */
    @JsonProperty("id")
    @Schema(description = "Internal database ID", example = "12345")
    private Long id;

    /**
     * Platform-agnostic unique user identifier.
     * For Slack: slackUserId
     * For Gmail: gmailUserSub or email
     */
    @JsonProperty("uniqueUserId")
    @Schema(description = "Platform-agnostic unique user identifier", example = "U1234567890")
    private String uniqueUserId;

    /**
     * User's email address (common across all platforms).
     */
    @JsonProperty("email")
    @Schema(description = "User email address", example = "john.doe@example.com")
    private String email;

    /**
     * User's display name (common across all platforms).
     */
    @JsonProperty("displayName")
    @Schema(description = "User display name", example = "John Doe")
    private String displayName;

    /**
     * User's first name.
     */
    @JsonProperty("firstName")
    @Schema(description = "User first name", example = "John")
    private String firstName;

    /**
     * User's last name.
     */
    @JsonProperty("lastName")
    @Schema(description = "User last name", example = "Doe")
    private String lastName;

    /**
     * Platform-agnostic avatar/profile picture URL.
     */
    @JsonProperty("avatarUrl")
    @Schema(description = "User avatar/profile picture URL",
            example = "https://avatars.example.com/user123.jpg")
    private String avatarUrl;

    /**
     * Email verification status.
     */
    @JsonProperty("emailVerified")
    @Schema(description = "Whether email is verified", example = "true")
    private Boolean emailVerified;

    /**
     * Deemerge internal user ID (maps to Lucy platform user).
     */
    @JsonProperty("deemergeUserId")
    @Schema(description = "Deemerge internal user ID", example = "user_123")
    private Long deemergeUserId;

    /**
     * Deemerge username.
     */
    @JsonProperty("deemergeUsername")
    @Schema(description = "Deemerge username", example = "john.doe")
    private String deemergeUsername;

    /**
     * Record creation timestamp.
     */
    @JsonProperty("createdAt")
    @Schema(description = "When user record was created")
    private LocalDateTime createdAt;

    /**
     * Record last update timestamp.
     */
    @JsonProperty("updatedAt")
    @Schema(description = "When user record was last updated")
    private LocalDateTime updatedAt;

    // ==================== Slack-Specific Fields ====================

    /**
     * Slack user ID (U-prefixed, e.g., U1234567890).
     * Only populated for Slack messages.
     */
    @JsonProperty("slackUserId")
    @Schema(description = "Slack user ID", example = "U1234567890")
    private String slackUserId;

    /**
     * Slack team/workspace ID.
     * Only populated for Slack messages.
     */
    @JsonProperty("teamId")
    @Schema(description = "Slack team/workspace ID", example = "T1234567890")
    private String teamId;

    /**
     * Slack team/workspace name.
     * Only populated for Slack messages.
     */
    @JsonProperty("teamName")
    @Schema(description = "Slack team/workspace name", example = "My Company")
    private String teamName;

    /**
     * Slack user's real name.
     */
    @JsonProperty("name")
    @Schema(description = "Slack user's real name", example = "John Doe")
    private String name;

    /**
     * Slack display name (normalized).
     */
    @JsonProperty("displayNameNormalized")
    @Schema(description = "Normalized display name", example = "john.doe")
    private String displayNameNormalized;

    /**
     * Slack real name (normalized).
     */
    @JsonProperty("realNameNormalized")
    @Schema(description = "Normalized real name", example = "john doe")
    private String realNameNormalized;

    /**
     * Slack user title/position.
     */
    @JsonProperty("title")
    @Schema(description = "User job title", example = "Senior Engineer")
    private String title;

    /**
     * Slack user phone number.
     */
    @JsonProperty("phone")
    @Schema(description = "User phone number", example = "+1-555-123-4567")
    private String phone;

    /**
     * Slack user pronouns.
     */
    @JsonProperty("pronouns")
    @Schema(description = "User pronouns", example = "he/him")
    private String pronouns;

    /**
     * Slack user status text.
     */
    @JsonProperty("statusText")
    @Schema(description = "User status text", example = "In a meeting")
    private String statusText;

    /**
     * Slack avatar hash.
     */
    @JsonProperty("avatarHash")
    @Schema(description = "Slack avatar hash")
    private String avatarHash;

    /**
     * Slack profile image URLs (various sizes).
     */
    @JsonProperty("imageOriginal")
    @Schema(description = "Original size profile image URL")
    private String imageOriginal;

    @JsonProperty("image24")
    @Schema(description = "24x24 profile image URL")
    private String image24;

    @JsonProperty("image32")
    @Schema(description = "32x32 profile image URL")
    private String image32;

    @JsonProperty("image48")
    @Schema(description = "48x48 profile image URL")
    private String image48;

    @JsonProperty("image72")
    @Schema(description = "72x72 profile image URL")
    private String image72;

    @JsonProperty("image192")
    @Schema(description = "192x192 profile image URL")
    private String image192;

    @JsonProperty("image512")
    @Schema(description = "512x512 profile image URL")
    private String image512;

    @JsonProperty("image1024")
    @Schema(description = "1024x1024 profile image URL")
    private String image1024;

    /**
     * Slack user profile last update timestamp (Unix epoch).
     */
    @JsonProperty("slackUpdatedAt")
    @Schema(description = "Slack profile last update timestamp")
    private Long slackUpdatedAt;

    // ==================== Gmail-Specific Fields ====================

    /**
     * Gmail user subject identifier (from OAuth token).
     * Only populated for Gmail messages.
     */
    @JsonProperty("gmailUserSub")
    @Schema(description = "Gmail user subject identifier", example = "107123456789012345678")
    private String gmailUserSub;

    /**
     * Full name from Gmail profile.
     */
    @JsonProperty("fullName")
    @Schema(description = "Full name from Gmail", example = "John Doe")
    private String fullName;

    /**
     * Given name from Gmail profile.
     */
    @JsonProperty("givenName")
    @Schema(description = "Given name from Gmail", example = "John")
    private String givenName;

    /**
     * Family name from Gmail profile.
     */
    @JsonProperty("familyName")
    @Schema(description = "Family name from Gmail", example = "Doe")
    private String familyName;

    /**
     * Gmail profile picture URL.
     */
    @JsonProperty("pictureUrl")
    @Schema(description = "Gmail profile picture URL",
            example = "https://lh3.googleusercontent.com/...")
    private String pictureUrl;

    /**
     * User locale from Gmail profile.
     */
    @JsonProperty("locale")
    @Schema(description = "User locale", example = "en")
    private String locale;

    /**
     * Gmail hosted domain (for workspace accounts).
     */
    @JsonProperty("hostedDomain")
    @Schema(description = "Gmail hosted domain", example = "example.com")
    private String hostedDomain;

    // ==================== Helper Methods ====================

    /**
     * Check if this is a Slack user (has Slack-specific fields).
     *
     * @return true if slackUserId is populated
     */
    public boolean isSlackUser() {
        return slackUserId != null && !slackUserId.isEmpty();
    }

    /**
     * Check if this is a Gmail user (has Gmail-specific fields).
     *
     * @return true if gmailUserSub is populated
     */
    public boolean isGmailUser() {
        return gmailUserSub != null && !gmailUserSub.isEmpty();
    }

    /**
     * Get the best available avatar URL.
     * Priority: avatarUrl > imageOriginal (Slack) > pictureUrl (Gmail)
     *
     * Helper method - excluded from JSON serialization.
     *
     * @return Best available avatar URL or null
     */
    @com.fasterxml.jackson.annotation.JsonIgnore
    public String getBestAvatarUrl() {
        if (avatarUrl != null && !avatarUrl.isEmpty()) {
            return avatarUrl;
        }
        if (imageOriginal != null && !imageOriginal.isEmpty()) {
            return imageOriginal;
        }
        if (pictureUrl != null && !pictureUrl.isEmpty()) {
            return pictureUrl;
        }
        return null;
    }

    /**
     * Get the best available display name.
     * Priority: displayName > fullName (Gmail) > name (Slack) > email
     *
     * Helper method - excluded from JSON serialization.
     *
     * @return Best available display name
     */
    @com.fasterxml.jackson.annotation.JsonIgnore
    public String getBestDisplayName() {
        if (displayName != null && !displayName.isEmpty()) {
            return displayName;
        }
        if (fullName != null && !fullName.isEmpty()) {
            return fullName;
        }
        if (name != null && !name.isEmpty()) {
            return name;
        }
        return email;
    }

    /**
     * Factory method to create from SlackUserDTO.
     *
     * @param slackUser Slack user DTO
     * @return Unified user DTO
     */
    public static IngestionUserDTO fromSlackUser(SlackUserDTO slackUser) {
        if (slackUser == null) {
            return null;
        }

        return IngestionUserDTO.builder()
                .id(slackUser.getId())
                .uniqueUserId(slackUser.getSlackUserId())
                .slackUserId(slackUser.getSlackUserId())
                .teamId(slackUser.getTeamId())
                .teamName(slackUser.getTeamName())
                .name(slackUser.getName())
                .email(slackUser.getEmail())
                .emailVerified(slackUser.getEmailConfirmed())
                .displayName(slackUser.getDisplayName())
                .displayNameNormalized(slackUser.getDisplayNameNormalized())
                .realNameNormalized(slackUser.getRealNameNormalized())
                .firstName(slackUser.getFirstName())
                .lastName(slackUser.getLastName())
                .title(slackUser.getTitle())
                .phone(slackUser.getPhone())
                .pronouns(slackUser.getPronouns())
                .statusText(slackUser.getStatusText())
                .avatarHash(slackUser.getAvatarHash())
                .avatarUrl(slackUser.getAvatarUrl())
                .imageOriginal(slackUser.getImageOriginal())
                .image24(slackUser.getImage24())
                .image32(slackUser.getImage32())
                .image48(slackUser.getImage48())
                .image72(slackUser.getImage72())
                .image192(slackUser.getImage192())
                .image512(slackUser.getImage512())
                .image1024(slackUser.getImage1024())
                .slackUpdatedAt(slackUser.getSlackUpdatedAt())
                .createdAt(slackUser.getCreatedAt())
                .updatedAt(slackUser.getUpdatedAt())
                .build();
    }
}
