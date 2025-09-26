package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for Gmail user information in messaging context
 * Used in Gmail ingestion events and Kafka messaging
 *
 * @author vudu
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GmailUserDTO {

    private Long deemergeUserId;
    private String deemergeUsername;

    // Platform-agnostic user identifier (new)
    private String uniqueUserId;

    // Legacy Gmail-specific identifier (maintained for backward compatibility)
    private String gmailUserSub;

    private String email;

    // New camelCase displayName field for improved user representation
    private String displayName;

    @JsonProperty("full_name")
    private String fullName;

    @JsonProperty("given_name")
    private String givenName;

    @JsonProperty("family_name")
    private String familyName;

    // Platform-agnostic avatar URL (new)
    private String avatarUrl;

    // Legacy picture URL (maintained for backward compatibility)
    @JsonProperty("picture_url")
    private String pictureUrl;

    private String locale;

    @JsonProperty("email_verified")
    private Boolean emailVerified;

    @JsonProperty("hosted_domain")
    private String hostedDomain;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}