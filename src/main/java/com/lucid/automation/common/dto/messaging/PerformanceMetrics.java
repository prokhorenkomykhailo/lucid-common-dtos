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
 * Performance and timing metrics for ingestion job.
 * Tracks timestamps, duration, and estimated completion.
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Performance and timing metrics")
public class PerformanceMetrics {

    @JsonProperty("started_at")
    @Schema(description = "When the job started", example = "2025-10-08T13:55:00Z")
    private Instant startedAt;

    @JsonProperty("last_update_at")
    @Schema(description = "Last progress update timestamp", example = "2025-10-08T14:03:22.123Z")
    private Instant lastUpdateAt;

    @JsonProperty("eta_at")
    @Schema(description = "Estimated completion timestamp", example = "2025-10-08T14:20:00Z")
    private Instant etaAt;

    @JsonProperty("duration_ms")
    @Schema(description = "Duration so far in milliseconds", example = "502000")
    private Long durationMs;

    @JsonProperty("time_left_eta_seconds")
    @Schema(description = "Estimated time remaining in seconds", example = "600")
    private Integer timeLeftEtaSeconds;
}
