package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Job identification and scope details for ingestion events.
 * Contains all necessary information to identify and categorize an ingestion job.
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Job identification and scope information")
public class JobDetails {

    @JsonProperty("job_id")
    @Schema(description = "Unique job identifier", example = "slack-job-18273", required = true)
    private String jobId;

    @JsonProperty("parent_id")
    @Schema(description = "Parent job ID for hierarchical job tracking", example = "tenant-123:2024-01-backfill")
    private String parentId;

    @JsonProperty("job_type")
    @Schema(description = "Type of ingestion job", example = "BACKFILL", required = true,
            allowableValues = {"REALTIME", "BACKFILL", "INCREMENTAL", "FULL_SYNC"})
    private String jobType;

    @JsonProperty("tenant_id")
    @Schema(description = "Tenant identifier", example = "tenant-123", required = true)
    private String tenantId;

    @JsonProperty("tenant_schema")
    @Schema(description = "Tenant database schema", example = "tenant_123_schema", required = true)
    private String tenantSchema;

    @JsonProperty("workspace_id")
    @Schema(description = "Workspace/team identifier from source system", example = "T123")
    private String workspaceId;

    @JsonProperty("team_id")
    @Schema(description = "Team identifier (Slack-specific)", example = "T123")
    private String teamId;

    @JsonProperty("channel_id")
    @Schema(description = "Channel identifier (Slack-specific)", example = "C456")
    private String channelId;

    @JsonProperty("user_id")
    @Schema(description = "User identifier who triggered the job", example = "U42")
    private String userId;

    @JsonProperty("trigger_source")
    @Schema(description = "What triggered this job", example = "SCHEDULED",
            allowableValues = {"SCHEDULED", "MANUAL", "API", "WEBHOOK", "RETRY"})
    private String triggerSource;

    @JsonProperty("requested_window")
    @Schema(description = "Time window requested for ingestion")
    private RequestedWindow requestedWindow;

    /**
     * Constants for job types
     */
    public static class JobType {
        public static final String REALTIME = "REALTIME";
        public static final String BACKFILL = "BACKFILL";
        public static final String INCREMENTAL = "INCREMENTAL";
        public static final String FULL_SYNC = "FULL_SYNC";
    }

    /**
     * Constants for trigger sources
     */
    public static class TriggerSource {
        public static final String SCHEDULED = "SCHEDULED";
        public static final String MANUAL = "MANUAL";
        public static final String API = "API";
        public static final String WEBHOOK = "WEBHOOK";
        public static final String RETRY = "RETRY";
    }
}
