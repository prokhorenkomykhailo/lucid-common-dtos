package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for stop ingestion request
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for stopping ingestion services")
public class StopIngestionRequestDTO {
    
    @JsonProperty("userId")
    @Schema(description = "User ID for which to stop ingestion", example = "user123", required = true)
    private String userId;
}
