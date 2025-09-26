package com.lucid.automation.common.dto.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SlackUserDTO {

    private Long id;
    private String slackUserId;
    private String teamId;
    private String name;
    private Boolean emailConfirmed;
    private String displayName;
    private String displayNameNormalized;
    private String realNameNormalized;
    private String email;
    private String title;
    private String phone;
    private String firstName;
    private String lastName;
    private String pronouns;
    private String statusText;
    private String avatarHash;
    private String imageOriginal;
    private String image24;
    private String image32;
    private String image48;
    private String image72;
    private String image192;
    private String image512;
    private String image1024;

    // Platform-agnostic fields for cross-platform consistency
    private String uniqueUserId;
    private String avatarUrl;

    private String teamName;
    private Long slackUpdatedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
