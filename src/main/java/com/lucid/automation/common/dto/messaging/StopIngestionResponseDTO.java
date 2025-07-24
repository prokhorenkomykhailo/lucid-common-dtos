package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for stop ingestion response
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response for stop ingestion operation")
public class StopIngestionResponseDTO {
    
    @JsonProperty("success")
    @Schema(description = "Whether the operation was successful", example = "true")
    private boolean success;
    
    @JsonProperty("message")
    @Schema(description = "Response message", example = "Ingestion stopped successfully")
    private String message;
    
    @JsonProperty("stoppedCount")
    @Schema(description = "Number of ingestion sources stopped", example = "1")
    private int stoppedCount;
}
