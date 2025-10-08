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
 * Requested time window for ingestion job.
 * Defines the time range that should be ingested.
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Time window requested for ingestion")
public class RequestedWindow {

    @JsonProperty("from_ts")
    @Schema(description = "Start of requested time window", example = "2024-01-01T00:00:00Z")
    private Instant fromTs;

    @JsonProperty("to_ts")
    @Schema(description = "End of requested time window", example = "2024-01-31T23:59:59Z")
    private Instant toTs;

    @JsonProperty("lookback_minutes")
    @Schema(description = "Lookback duration in minutes from now", example = "43200")
    private Integer lookbackMinutes;
}
