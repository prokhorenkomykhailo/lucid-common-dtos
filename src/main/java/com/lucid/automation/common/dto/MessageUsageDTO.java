package com.lucid.automation.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * DTO for reporting message usage events from ingestion services to Kafka
 * Published by ingestion services (Slack, Gmail) to track message processing
 * Consumed by MessageUsageConsumer to aggregate statistics
 * 
 * @author vudu
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageUsageDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Tenant identifier for multi-tenancy
     */
    private UUID tenantId;

    /**
     * Source of the message (e.g., "slack", "gmail")
     */
    private String source;

    /**
     * Number of messages processed in this event
     */
    private long messagesProcessed;

    /**
     * Number of messages sent for AI enrichment
     */
    private long messagesEnriched;

    /**
     * Number of conversations created
     */
    private long conversationsCreated;

    /**
     * Number of attachments processed
     */
    private long attachmentsProcessed;

    /**
     * Total message count (may differ from messagesProcessed if some are filtered)
     */
    private long totalMessages;

    /**
     * Timestamp when this event occurred
     */
    private Instant timestamp;

    /**
     * Additional metadata for tracking and debugging
     */
    private String metadata;

    /**
     * Workspace or environment identifier
     */
    private UUID workspaceId;

}
