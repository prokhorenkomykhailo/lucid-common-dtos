package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lucid.automation.common.constants.PlatformConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * DTO representing a connection to an external service (Slack, Gmail, Outlook, etc.)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Represents a connection to an external service for a user")
public class ConnectionDTO {

    @JsonProperty("connectionType")
    @Schema(description = "Type/source of the connection",
            example = PlatformConstants.SLACK,
            allowableValues = {PlatformConstants.SLACK, PlatformConstants.GMAIL, PlatformConstants.OUTLOOK, PlatformConstants.TEAMS})
    private String connectionType;

    @JsonProperty("teamId")
    @Schema(description = "External service workspace/team ID (e.g., Slack team ID)", example = "T01234567")
    private String teamId;

    @JsonProperty("teamName")
    @Schema(description = "External service workspace/team name", example = "My Company Workspace")
    private String teamName;

    @JsonProperty("tenantId")
    @Schema(description = "Tenant ID", example = "tenant-123")
    private String tenantId;

    @JsonProperty("tenantSchema")
    @Schema(description = "Tenant schema", example = "tenant_123_schema")
    private String tenantSchema;

    @JsonProperty("userId")
    @Schema(description = "Deemerge user ID", example = "user-456")
    private String userId;

    @JsonProperty("userName")
    @Schema(description = "Deemerge user display name", example = "John Doe")
    private String userName;

    @JsonProperty("externalUserId")
    @Schema(description = "External service user ID (e.g., Slack user ID, Gmail user ID)", example = "U01234567")
    private String externalUserId;

    @JsonProperty("isActive")
    @Schema(description = "Whether the connection is active", example = "true")
    private boolean isActive;

    @JsonProperty("createdAt")
    @Schema(description = "When the connection was created")
    private Instant createdAt;

    @JsonProperty("updatedAt")
    @Schema(description = "When the connection was last updated")
    private Instant updatedAt;

    @JsonProperty("lastRefreshed")
    @Schema(description = "When the token was last refreshed")
    private Instant lastRefreshed;

    @JsonProperty("hasValidToken")
    @Schema(description = "Whether the connection has a valid access token", example = "true")
    private boolean hasValidToken;

    @JsonProperty("scope")
    @Schema(description = "OAuth scopes granted", example = "channels:read,chat:write")
    private String scope;
}
