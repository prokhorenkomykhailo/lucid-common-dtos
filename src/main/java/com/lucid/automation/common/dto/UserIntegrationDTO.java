/**
 * File: UserIntegrationDTO.java
 * Author: Vu
 * Date: 10-07-2025
 * Description:
 * Data Transfer Object for user integration response from auth service.
 * Contains user information including integration connection status and details.
 */

package com.lucid.automation.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserIntegrationDTO {

    private Long id;
    private String email;
    private String roleName;
    private Long roleId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;
    private String profileImage;
    private String externalId;
    private UUID tenantId;
    private String tenantSchema;
    
    // Integration fields
    private Boolean slackConnected;
    private Boolean gmailConnected;
    private Boolean outlookConnected;
    private String slackUserId;
    private String gmailAddress;
    private String outlookAddress;
    private LocalDateTime slackConnectedDate;
    private LocalDateTime gmailConnectedDate;
    private LocalDateTime outlookConnectedDate;
}
