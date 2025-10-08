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
 * Error and failure information for failed or partially failed jobs.
 * Contains details about what went wrong during ingestion.
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Error and failure information")
public class FailureInfo {

    @JsonProperty("error_code")
    @Schema(description = "Machine-readable error code", example = "AUTH_FAILED")
    private String errorCode;

    @JsonProperty("error_message")
    @Schema(description = "Human-readable error message", example = "Authentication failed: token expired")
    private String errorMessage;

    @JsonProperty("failed_at")
    @Schema(description = "When the failure occurred", example = "2025-10-08T14:15:30Z")
    private Instant failedAt;

    @JsonProperty("retry_count")
    @Schema(description = "Number of retry attempts", example = "3")
    private Integer retryCount;

    @JsonProperty("is_retryable")
    @Schema(description = "Whether this error can be retried", example = "true")
    private Boolean isRetryable;

    @JsonProperty("error_details")
    @Schema(description = "Additional error details or stack traces")
    private List<String> errorDetails;
}
