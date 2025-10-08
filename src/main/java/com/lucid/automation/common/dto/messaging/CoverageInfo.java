package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

/**
 * Coverage information including date ranges and distinct days ingested.
 * Tracks the temporal scope of data that has been ingested.
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Coverage information with date ranges and distinct days")
public class CoverageInfo {

    @JsonProperty("ingested_from_ts")
    @Schema(description = "Earliest message timestamp ingested", example = "2024-01-01T00:00:03Z")
    private Instant ingestedFromTs;

    @JsonProperty("ingested_to_ts")
    @Schema(description = "Latest message timestamp ingested", example = "2024-01-28T18:42:11Z")
    private Instant ingestedToTs;

    @JsonProperty("distinct_days_total")
    @Schema(description = "Total number of distinct calendar days with data", example = "28")
    private Integer distinctDaysTotal;

    @JsonProperty("distinct_days_new")
    @Schema(description = "Number of new distinct days ingested in this job", example = "7")
    private Integer distinctDaysNew;

    @JsonProperty("per_scope")
    @Schema(description = "Per-scope statistics (e.g., per channel, per folder)")
    private List<PerScopeStats> perScope;
}
