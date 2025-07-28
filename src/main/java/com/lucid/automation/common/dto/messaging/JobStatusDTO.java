package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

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
    @Schema(description = "Unique identifier for the ingestion job", example = "job_abc123def456")
    private String jobId;
    
    @JsonProperty("status")
    @Schema(description = "Current job status", example = "RUNNING")
    private String status;
    
    @JsonProperty("progress")
    @Schema(description = "Progress percentage (0-100)", example = "45.5")
    private Float progressPercentage;
    
    @JsonProperty("messagesCrawled")
    @Schema(description = "Number of messages processed so far", example = "150")
    private Integer messagesCrawled;
    
    @JsonProperty("channelsProcessed")
    @Schema(description = "Number of channels processed", example = "2")
    private Integer channelsProcessed;
    
    @JsonProperty("teamsProcessed")
    @Schema(description = "Number of teams processed", example = "1")
    private Integer teamsProcessed;
    
    @JsonProperty("startTime")
    @Schema(description = "When the job started processing", example = "2025-01-11T10:30:00")
    private LocalDateTime startTime;
    
    @JsonProperty("estimatedCompletionTime")
    @Schema(description = "Estimated completion time", example = "2025-01-11T10:35:00")
    private LocalDateTime estimatedCompletionTime;
    
    @JsonProperty("endTime")
    @Schema(description = "When the job completed (if finished)", example = "2025-01-11T10:32:15")
    private LocalDateTime endTime;
    
    @JsonProperty("durationMs")
    @Schema(description = "Duration in milliseconds (if completed)", example = "135000")
    private Long durationMs;
    
    @JsonProperty("processedChannels")
    @Schema(description = "List of processed channel IDs", example = "[\"C1234567890\", \"C0987654321\"]")
    private List<String> processedChannels;
    
    @JsonProperty("processedTeams")
    @Schema(description = "List of processed team IDs", example = "[\"T1234567890\"]")
    private List<String> processedTeams;
    
    @JsonProperty("errors")
    @Schema(description = "List of any errors encountered", example = "[]")
    private List<String> errors;
    
    @JsonProperty("errorMessage")
    @Schema(description = "Main error message if job failed", example = "Authentication failed")
    private String errorMessage;
    
    @JsonProperty("createdAt")
    @Schema(description = "When the job was created", example = "2025-01-11T10:29:00")
    private LocalDateTime createdAt;
    
    @JsonProperty("updatedAt")
    @Schema(description = "Last update time", example = "2025-01-11T10:31:30")
    private LocalDateTime updatedAt;
    
    @JsonProperty("userId")
    @Schema(description = "User ID who requested the job", example = "user123")
    private String userId;
    
    @JsonProperty("tenantId")
    @Schema(description = "Tenant ID", example = "tenant123")
    private String tenantId;
    
    @JsonProperty("jobParameters")
    @Schema(description = "Original job parameters")
    private JobParametersDTO jobParameters;
    
    @JsonProperty("estimatedTimeLeft")
    @Schema(description = "Estimated time left in milliseconds until job completion", example = "12000")
    private Long estimatedTimeLeft;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "Original job parameters")
    public static class JobParametersDTO {
        
        @JsonProperty("teamId")
        @Schema(description = "Target team ID", example = "T1234567890")
        private String teamId;
        
        @JsonProperty("channelId")
        @Schema(description = "Specific channel ID if targeting single channel", example = "C1234567890")
        private String channelId;
        
        @JsonProperty("channelName")
        @Schema(description = "Name of the channel if targeting single channel", example = "general")
        private String channelName;
        
        @JsonProperty("force")
        @Schema(description = "Whether this is a force re-ingestion", example = "false")
        private Boolean force;
    }
}
