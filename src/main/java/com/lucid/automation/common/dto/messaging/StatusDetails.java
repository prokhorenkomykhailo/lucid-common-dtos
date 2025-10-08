package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Current status with progress metrics, coverage information, and performance data.
 * Contains all telemetry about the current state of an ingestion job.
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Current status with metrics, coverage, and performance")
public class StatusDetails {

    @JsonProperty("stage")
    @Schema(description = "Current processing stage", example = "INGESTING_MESSAGES", required = true)
    private String stage;

    @JsonProperty("status")
    @Schema(description = "Overall job status", example = "PROCESSING", required = true,
            allowableValues = {"PROCESSING", "COMPLETED", "FAILED", "CANCELLED"})
    private String status;

    @JsonProperty("percent_complete")
    @Schema(description = "Progress percentage (0-100)", example = "57.5", required = true)
    private Double percentComplete;

    @JsonProperty("progress_metrics")
    @Schema(description = "Quantitative progress metrics")
    private ProgressMetrics progressMetrics;

    @JsonProperty("coverage")
    @Schema(description = "Coverage information including date ranges and distinct days")
    private CoverageInfo coverage;

    @JsonProperty("performance")
    @Schema(description = "Performance and timing metrics")
    private PerformanceMetrics performance;

    @JsonProperty("failures")
    @Schema(description = "Error details if status is FAILED or partial failures")
    private FailureInfo failures;

    @JsonProperty("service_specific")
    @Schema(description = "Service-specific metrics and metadata (extensible)")
    private Map<String, Object> serviceSpecific;

    /**
     * Constants for stages
     */
    public static class Stage {
        public static final String QUEUED = "QUEUED";
        public static final String STARTING = "STARTING";
        public static final String INGESTING_MESSAGES = "INGESTING_MESSAGES";
        public static final String PROCESSING_ATTACHMENTS = "PROCESSING_ATTACHMENTS";
        public static final String FINALIZING = "FINALIZING";
        public static final String COMPLETED = "COMPLETED";
        public static final String FAILED = "FAILED";
    }

    /**
     * Constants for status values
     */
    public static class Status {
        public static final String PROCESSING = "PROCESSING";
        public static final String COMPLETED = "COMPLETED";
        public static final String FAILED = "FAILED";
        public static final String CANCELLED = "CANCELLED";
    }
}
