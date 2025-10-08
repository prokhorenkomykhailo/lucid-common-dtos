package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Per-scope statistics for granular coverage tracking.
 * Provides breakdown by channel, folder, or other grouping dimension.
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Statistics for a specific scope (channel, folder, etc.)")
public class PerScopeStats {

    @JsonProperty("scope_type")
    @Schema(description = "Type of scope", example = "CHANNEL", allowableValues = {"CHANNEL", "FOLDER", "LABEL", "WORKSPACE"})
    private String scopeType;

    @JsonProperty("scope_id")
    @Schema(description = "Identifier for the scope", example = "C456")
    private String scopeId;

    @JsonProperty("display_name")
    @Schema(description = "Human-readable name", example = "support-escalations")
    private String displayName;

    @JsonProperty("messages")
    @Schema(description = "Number of messages in this scope", example = "6200")
    private Long messages;

    @JsonProperty("distinct_days")
    @Schema(description = "Distinct days with data in this scope", example = "28")
    private Integer distinctDays;

    /**
     * Constants for scope types
     */
    public static class ScopeType {
        public static final String CHANNEL = "CHANNEL";
        public static final String FOLDER = "FOLDER";
        public static final String LABEL = "LABEL";
        public static final String WORKSPACE = "WORKSPACE";
    }
}
