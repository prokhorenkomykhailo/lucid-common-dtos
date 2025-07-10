/**
 * File: UpdateIntegrationDto.java
 * Author: Vu
 * Date: 10-07-2025
 * Description:
 * Data Transfer Object for updating user integration connections.
 * Used by services to update integration status for users.
 */

package com.lucid.automation.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateIntegrationDto {

    private Boolean slackConnected;
    private Boolean gmailConnected;
    private Boolean outlookConnected;
    private String slackUserId;
    private String gmailAddress;
    private String outlookAddress;
}
