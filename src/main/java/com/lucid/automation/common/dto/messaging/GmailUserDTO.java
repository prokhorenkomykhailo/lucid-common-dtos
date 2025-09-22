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
    private String gmailUserSub;
    private String email;

    @JsonProperty("full_name")
    private String fullName;

    @JsonProperty("given_name")
    private String givenName;

    @JsonProperty("family_name")
    private String familyName;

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