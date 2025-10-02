package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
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
     * Platform-specific metadata.
     * Type determined by sourceType:
     * - "SLACK" → MetadataDTO
     * - "GMAIL" → GmailMetadata
     */
    @JsonProperty("metadata")
    @JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
        property = "sourceType",
        visible = true,
        defaultImpl = MetadataDTO.class  // Default for backward compatibility
    )
    @JsonSubTypes({
        @JsonSubTypes.Type(value = MetadataDTO.class, name = "SLACK"),
        @JsonSubTypes.Type(value = GmailMetadata.class, name = "GMAIL")
    })
    @Schema(description = "Platform-specific metadata",
            oneOf = {MetadataDTO.class, GmailMetadata.class})
    private Object metadata;

    /**
     * Platform-specific message.
     * Type determined by sourceType:
     * - "SLACK" → MessageDTO
     * - "GMAIL" → GmailMessage
     */
    @JsonProperty("message")
    @JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
        property = "sourceType",
        visible = true,
        defaultImpl = MessageDTO.class  // Default for backward compatibility
    )
    @JsonSubTypes({
        @JsonSubTypes.Type(value = MessageDTO.class, name = "SLACK"),
        @JsonSubTypes.Type(value = GmailMessage.class, name = "GMAIL")
    })
    @Schema(description = "Platform-specific message",
            oneOf = {MessageDTO.class, GmailMessage.class})
    private Object message;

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

    // ==================== Type-Safe Getter Methods ====================

    /**
     * Get message as Slack MessageDTO.
     * @return MessageDTO for Slack messages
     * @throws ClassCastException if not a Slack message
     */
    public MessageDTO getSlackMessage() {
        if (message instanceof MessageDTO) {
            return (MessageDTO) message;
        }
        throw new ClassCastException("Message is not MessageDTO. sourceType: " + sourceType);
    }

    /**
     * Get message as Gmail GmailMessage.
     * @return GmailMessage for Gmail messages
     * @throws ClassCastException if not a Gmail message
     */
    public GmailMessage getGmailMessage() {
        if (message instanceof GmailMessage) {
            return (GmailMessage) message;
        }
        throw new ClassCastException("Message is not GmailMessage. sourceType: " + sourceType);
    }

    /**
     * Get metadata as Slack MetadataDTO.
     * @return MetadataDTO for Slack messages
     * @throws ClassCastException if not a Slack message
     */
    public MetadataDTO getSlackMetadata() {
        if (metadata instanceof MetadataDTO) {
            return (MetadataDTO) metadata;
        }
        throw new ClassCastException("Metadata is not MetadataDTO. sourceType: " + sourceType);
    }

    /**
     * Get metadata as Gmail GmailMetadata.
     * @return GmailMetadata for Gmail messages
     * @throws ClassCastException if not a Gmail message
     */
    public GmailMetadata getGmailMetadata() {
        if (metadata instanceof GmailMetadata) {
            return (GmailMetadata) metadata;
        }
        throw new ClassCastException("Metadata is not GmailMetadata. sourceType: " + sourceType);
    }

    /**
     * Get user information (works for all platforms).
     * @return Universal user DTO
     */
    public IngestionUserDTO getUser() {
        return user;
    }

    /**
     * Set user information.
     * @param user Universal user DTO
     */
    public void setUser(IngestionUserDTO user) {
        this.user = user;
    }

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
