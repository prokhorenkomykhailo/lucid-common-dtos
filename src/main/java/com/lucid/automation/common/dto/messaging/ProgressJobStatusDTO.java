package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO for job progress status reporting to Kafka ingestion-progress topic
 * Used for real-time progress updates of ingestion and topic creation jobs
 *
 * @deprecated Use {@link IngestionStatusEvent} instead for enhanced progress tracking with:
 *   - Event versioning for schema evolution
 *   - Rich progress metrics (messages, conversations, attachments, bytes)
 *   - Coverage tracking (date ranges, distinct days, per-scope stats)
 *   - Performance metrics (timestamps, duration, ETA)
 *   - Multi-source support (Slack, Gmail, future sources)
 *
 * This DTO will be maintained for backward compatibility during the Phase 2 rollout
 * and will be removed in version 2.0.0 after all services migrate to the new schema.
 *
 * Migration guide: See docs/INGESTION_PROGRESS_MIGRATION_GUIDE.md
 *
 * @since 1.0.0
 * @author vudu
 */
@Deprecated(since = "1.3.0", forRemoval = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Real-time progress status of ingestion and topic creation jobs (DEPRECATED: Use IngestionStatusEvent)")
public class ProgressJobStatusDTO {

    @JsonProperty("job_id")
    @Schema(description = "Unique identifier for the job", example = "job-123", required = true)
    private String jobId;

    @JsonProperty("parent_id")
    @Schema(description = "Parent job ID for grouping related ingestion jobs. If the job is a parent, this should match jobId", example = "parent-xyz789", required = true)
    private String parentId;

    @JsonProperty("type")
    @Schema(description = "Type of job for progress reporting", example = "INGESTION", required = true, allowableValues = {"INGESTION", "CREATION"})
    private String type;

    @JsonProperty("tenant_id")
    @Schema(description = "Tenant identifier", example = "tenant-xyz", required = true)
    private String tenantId;

    @JsonProperty("tenant_schema")
    @Schema(description = "Tenant database schema", example = "tenant_xyz_schema", required = true)
    private String tenantSchema;

    @JsonProperty("stage")
    @Schema(description = "Current stage of the job", example = "ingesting", required = true)
    private String stage;

    @JsonProperty("percent")
    @Schema(description = "Progress percentage (0-100)", example = "42", required = true)
    private Integer percent;

    @JsonProperty("topics")
    @Schema(description = "List of topics being processed", required = false)
    private List<TopicProgress> topics;

    @JsonProperty("timestamp")
    @Schema(description = "ISO 8601 timestamp of the status update", example = "2025-08-21T03:00:00Z", required = true)
    private String timestamp;

    @JsonProperty("time_left_eta")
    @Schema(description = "Estimated time left in seconds", example = "120", required = false)
    private Integer timeLeftEta;

    /**
     * Represents progress information for individual topics
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "Progress information for individual topics")
    public static class TopicProgress {

        @JsonProperty("id")
        @Schema(description = "Topic identifier", example = "topic-1")
        private String id;

        @JsonProperty("name")
        @Schema(description = "Topic name", example = "Invoices")
        private String name;

        @JsonProperty("status")
        @Schema(description = "Topic processing status", example = "pending")
        private String status;

        @JsonProperty("percent")
        @Schema(description = "Topic progress percentage", example = "20")
        private Integer percent;
    }
}
