package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Enhanced event DTO for ingestion progress tracking with rich telemetry.
 * This is the Phase 2 evolution of {@link ProgressJobStatusDTO} with:
 * - Event versioning for schema evolution
 * - Rich progress metrics (messages, conversations, attachments, bytes)
 * - Coverage tracking (date ranges, distinct days, per-scope stats)
 * - Performance metrics (timestamps, duration, ETA)
 * - Service-specific extensions
 * - Multi-source support (Slack, Gmail, future sources)
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Enhanced ingestion progress event with rich telemetry and versioning")
public class IngestionStatusEvent {

    @JsonProperty("event_version")
    @Schema(description = "Event schema version for version negotiation", example = "1.0.0", required = true)
    private String eventVersion;

    @JsonProperty("emitted_at")
    @Schema(description = "ISO 8601 timestamp when event was emitted", example = "2025-10-08T14:03:22.145Z", required = true)
    private Instant emittedAt;

    @JsonProperty("producer_service")
    @Schema(description = "Service that produced this event", example = "SLACK_INGESTION", required = true, 
            allowableValues = {"SLACK_INGESTION", "GMAIL_INGESTION", "TEAMS_INGESTION"})
    private String producerService;

    @JsonProperty("status_type")
    @Schema(description = "Type of status update", example = "PROGRESS", required = true,
            allowableValues = {"PROGRESS", "SNAPSHOT", "FINAL", "HEARTBEAT"})
    private String statusType;

    @JsonProperty("job")
    @Schema(description = "Job identification and scope details", required = true)
    private JobDetails job;

    @JsonProperty("status")
    @Schema(description = "Current status with metrics, coverage, and performance", required = true)
    private StatusDetails status;

    /**
     * Constants for event versioning
     */
    public static class EventVersion {
        public static final String V1_0_0 = "1.0.0";
    }

    /**
     * Constants for producer service identifiers
     */
    public static class ProducerService {
        public static final String SLACK_INGESTION = "SLACK_INGESTION";
        public static final String GMAIL_INGESTION = "GMAIL_INGESTION";
        public static final String TEAMS_INGESTION = "TEAMS_INGESTION";
    }

    /**
     * Constants for status types
     */
    public static class StatusType {
        public static final String PROGRESS = "PROGRESS";       // Regular progress update
        public static final String SNAPSHOT = "SNAPSHOT";       // Complete state snapshot
        public static final String FINAL = "FINAL";             // Final completion/failure event
        public static final String HEARTBEAT = "HEARTBEAT";     // Keepalive for long-running jobs
    }
}
