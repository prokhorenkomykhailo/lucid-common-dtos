package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Quantitative progress metrics for ingestion job.
 * Tracks counts of processed items and data volume.
 *
 * @author vudu
 * @since 1.3.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Quantitative progress metrics")
public class ProgressMetrics {

    @JsonProperty("messages_processed")
    @Schema(description = "Total number of messages processed", example = "18540")
    private Long messagesProcessed;

    @JsonProperty("conversations_processed")
    @Schema(description = "Number of unique conversations/threads processed", example = "742")
    private Long conversationsProcessed;

    @JsonProperty("attachments_processed")
    @Schema(description = "Number of attachments processed", example = "124")
    private Long attachmentsProcessed;

    @JsonProperty("bytes_processed")
    @Schema(description = "Total bytes of data processed", example = "91563200")
    private Long bytesProcessed;

    @JsonProperty("channels_processed")
    @Schema(description = "Number of channels/folders processed", example = "15")
    private Integer channelsProcessed;

    @JsonProperty("teams_processed")
    @Schema(description = "Number of teams/workspaces processed", example = "1")
    private Integer teamsProcessed;

    @JsonProperty("last_message_fetched_at")
    @Schema(description = "Timestamp of the last message fetched", example = "2025-10-10T14:24:58")
    private java.time.LocalDateTime lastMessageFetchedAt;
}
