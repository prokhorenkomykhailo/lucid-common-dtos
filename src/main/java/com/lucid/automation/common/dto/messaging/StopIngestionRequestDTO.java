package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
    
    @NotBlank(message = "User ID is required")
    @Pattern(regexp = "^[0-9]+$", message = "User ID must be numeric")
    @JsonProperty("userId")
    @Schema(description = "User ID for which to stop ingestion", example = "12345", required = true)
    private String userId;
}
