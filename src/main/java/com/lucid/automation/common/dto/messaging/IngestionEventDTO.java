package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Universal DTO for publishing messages to Kafka for AI processing.
 * Supports multiple platforms: Slack, Gmail, and future integrations.
 *
 * Uses polymorphic deserialization based on sourceType field to automatically
 * map platform-specific message, metadata, and user structures.
 *
 * @author vudu
 * @since 2025-10-02 - Enhanced to support both Slack and Gmail
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Universal ingestion event for all platforms (Slack, Gmail)")
public class IngestionEventDTO {

    /**
     * Platform source type discriminator.
     * Valid values: "SLACK", "GMAIL"
     * Used for polymorphic deserialization of message, metadata, and user fields.
     */
    @JsonProperty("sourceType")
    @Schema(description = "Platform source type",
            example = "SLACK",
            allowableValues = {"SLACK", "GMAIL"})
    @Builder.Default
    private String sourceType = "SLACK";  // Default for backward compatibility

    @JsonProperty("tenantId")
    @Schema(description = "Tenant identifier", example = "tenant_abc123")
    private String tenantId;

    @JsonProperty("tenantSchema")
    @Schema(description = "Tenant database schema", example = "tenant_abc123_schema")
    private String tenantSchema;

    @JsonProperty("deemergeUserId")
    @Schema(description = "Deemerge internal user ID", example = "user_123")
    private String deemergeUserId;

    @JsonProperty("deemergeUserName")
    @Schema(description = "Deemerge user display name", example = "John Doe")
    private String deemergeUserName;

    /**
     * Unified metadata for all platforms.
     * Contains both Slack and Gmail fields; platform-specific fields are nullable.
     * Only relevant fields are populated based on the source platform.
     */
    @JsonProperty("metadata")
    @Schema(description = "Unified metadata for all platforms (Slack, Gmail)")
    private MetadataDTO metadata;

    /**
     * Universal message supporting all platforms.
     * Contains both Slack and Gmail fields; platform-specific fields are nullable.
     * Replaces the polymorphic message handling with a single unified type.
     */
    @JsonProperty("message")
    @Schema(description = "Universal message information for all platforms")
    private IngestionMessageDTO message;

    /**
     * Universal user information supporting all platforms.
     * Contains both Slack and Gmail fields; platform-specific fields are nullable.
     */
    @JsonProperty("user")
    @Schema(description = "Universal user information for all platforms")
    private IngestionUserDTO user;

    @JsonProperty("ingestedAt")
    @Schema(description = "When message was ingested", example = "2025-10-02T10:15:30Z")
    private Instant ingestedAt;

    @JsonProperty("forceEnrichment")
    @Schema(description = "Force AI enrichment even if already processed")
    @Builder.Default
    private Boolean forceEnrichment = false;

    // ==================== Convenience Access Methods ====================
    // Note: Lombok @Data generates standard getters/setters for all fields
    // including getMessage(), getUser(), getMetadata()

    // ==================== Convenience Check Methods ====================

    /**
     * Check if this is a Slack message.
     * @return true if sourceType is "SLACK"
     */
    public boolean isSlackMessage() {
        return "SLACK".equalsIgnoreCase(sourceType);
    }

    /**
     * Check if this is a Gmail message.
     * @return true if sourceType is "GMAIL"
     */
    public boolean isGmailMessage() {
        return "GMAIL".equalsIgnoreCase(sourceType);
    }
}
