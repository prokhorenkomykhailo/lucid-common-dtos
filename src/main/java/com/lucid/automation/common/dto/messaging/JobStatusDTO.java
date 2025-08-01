package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for job status response - provides current status and progress
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Current status and progress of an ingestion job")
public class JobStatusDTO {

    @JsonProperty("jobId")
    @Schema(description = "Unique identifier for the ingestion job", example = "job_b482b8eb9934467eaf7080344774d17b")
    private String jobId;

    @JsonProperty("userId")
    @Schema(description = "User ID who requested the job", example = "153")
    private String userId;

    @JsonProperty("status")
    @Schema(description = "Current job status", example = "COMPLETED")
    private String status;

    @JsonProperty("progress")
    @Schema(description = "Progress percentage (0-100)", example = "100.0")
    private Float progress;

    @JsonProperty("messagesCrawled")
    @Schema(description = "Number of messages processed so far", example = "0")
    private Integer messagesCrawled;

    @JsonProperty("channelsProcessed")
    @Schema(description = "Number of channels processed", example = "0")
    private Integer channelsProcessed;

    @JsonProperty("teamsProcessed")
    @Schema(description = "Number of teams processed", example = "1")
    private Integer teamsProcessed;

    @JsonProperty("durationMs")
    @Schema(description = "Duration in milliseconds (if completed)", example = "21361")
    private Long durationMs;

    @JsonProperty("startTime")
    @Schema(description = "When the job started processing", example = "2025-07-30T07:00:00.67858")
    private LocalDateTime startTime;

    @JsonProperty("endTime")
    @Schema(description = "When the job completed (if finished)", example = "2025-07-30T07:00:22.040082")
    private LocalDateTime endTime;

    @JsonProperty("createdAt")
    @Schema(description = "When the job was created", example = "2025-07-30T07:00:00.678604")
    private LocalDateTime createdAt;

    @JsonProperty("updatedAt")
    @Schema(description = "Last update time", example = "2025-07-30T07:00:22.041063")
    private LocalDateTime updatedAt;

    @JsonProperty("estimatedCompletionTime")
    @Schema(description = "Estimated completion time", example = "2025-07-30T07:00:22.037004")
    private LocalDateTime estimatedCompletionTime;

    @JsonProperty("estimatedTimeLeft")
    @Schema(description = "Estimated time left in milliseconds until job completion", example = "0")
    private Long estimatedTimeLeft;
}
