package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * DTO for user deletion events published to Kafka
 * This event notifies other services that a user has been deleted and cleanup is required
 *
 * @author AI Assistant
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDeletionEventDTO {

    /**
     * Unique event identifier for tracking and idempotency
     */
    @JsonProperty("eventId")
    private String eventId;

    /**
     * Type of deletion event
     */
    @JsonProperty("eventType")
    private UserDeletionEventType eventType;

    /**
     * External ID of the user being deleted
     */
    @JsonProperty("userExternalId")
    private String userExternalId;

    /**
     * User's email address
     */
    @JsonProperty("userEmail")
    private String userEmail;

    /**
     * User's display name
     */
    @JsonProperty("userName")
    private String userName;

    /**
     * Tenant ID the user belongs to
     */
    @JsonProperty("tenantId")
    private String tenantId;

    /**
     * Tenant schema for multi-tenancy
     */
    @JsonProperty("tenantSchema")
    private String tenantSchema;

    /**
     * Timestamp when the deletion was requested
     */
    @JsonProperty("deletionRequestedAt")
    private Instant deletionRequestedAt;

    /**
     * Timestamp when the user was finally deleted
     */
    @JsonProperty("deletedAt")
    private Instant deletedAt;

    /**
     * Timestamp when the event was created
     */
    @JsonProperty("eventTimestamp")
    private Instant eventTimestamp;

    /**
     * Optional reason for deletion
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Service that initiated the deletion
     */
    @JsonProperty("initiatingService")
    private String initiatingService;

    /**
     * Correlation ID for tracking across services
     */
    @JsonProperty("correlationId")
    private String correlationId;

    /**
     * Enum for different types of user deletion events
     */
    public enum UserDeletionEventType {
        /**
         * User has requested deletion (soft delete)
         */
        DELETION_REQUESTED,

        /**
         * User deletion has been finalized (hard delete)
         */
        DELETION_FINALIZED,

        /**
         * User deletion has been cancelled
         */
        DELETION_CANCELLED
    }
}
