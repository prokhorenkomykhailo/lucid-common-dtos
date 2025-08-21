package com.lucid.automation.common.dto.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Event for tenant offboarding operations
 * Published during offboarding lifecycle for audit trails and system notifications
 * This event is shared across services for consistent tenant offboarding tracking
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TenantOffboardingEvent {

    /**
     * The tenant ID
     */
    private UUID tenantId;

    /**
     * The tenant name
     */
    private String tenantName;

    /**
     * Type of offboarding event (INITIATED, CANCELLED, FINALIZED, FINALIZATION_FAILED)
     */
    private String eventType;

    /**
     * Current tenant status
     */
    private String status;

    /**
     * When the deletion was scheduled
     */
    private LocalDateTime scheduledAt;

    /**
     * Who scheduled the deletion
     */
    private String scheduledBy;

    /**
     * Number of retention days
     */
    private Integer retentionDays;

    /**
     * Reason for the offboarding
     */
    private String reason;

    /**
     * When this event was generated
     */
    private LocalDateTime timestamp;

    /**
     * KMS key alias if applicable
     */
    private String kmsKeyAlias;

    /**
     * Schema name if applicable
     */
    private String schemaName;

    /**
     * Service that generated this event
     */
    private String sourceService;
}
