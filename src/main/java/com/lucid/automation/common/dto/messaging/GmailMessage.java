package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.lucid.automation.common.constants.PlatformConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.Instant;
import java.util.List;

/**
 * DTO for Gmail message representation in messaging context
 * Used in Gmail ingestion events and Kafka messaging
 *
 * @author vudu
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "Gmail message representation")
public class GmailMessage {

    @JsonProperty("id")
    @Schema(description = "Message ID")
    private String id;

    @JsonProperty("ts")
    @Schema(description = "Timestamp string from source system")
    private String ts;

    @JsonProperty("tenantId")
    @Schema(description = "Tenant ID")
    private String tenantId;

    @JsonProperty("tenantSchema")
    @Schema(description = "Tenant schema")
    private String tenantSchema;

    @JsonProperty("deemergeId")
    @Schema(description = "Deemerge user ID")
    private String deemergeId;

    @JsonProperty("deemergeName")
    @Schema(description = "Deemerge user name")
    private String deemergeName;

    @JsonProperty("text")
    @Schema(description = "Message text content")
    private String text;

    @JsonProperty("source")
    @Schema(description = "Source platform of the message", example = PlatformConstants.GMAIL)
    @Builder.Default
    private String source = PlatformConstants.GMAIL;

    @JsonProperty("type")
    @Schema(description = "Message type")
    private MessageType type;

    @JsonProperty("clientMsgId")
    @Schema(description = "Client-side message ID")
    private String clientMsgId;

    @JsonProperty("threadTs")
    @Schema(description = "Thread timestamp for threaded messages")
    private String threadTs;

    @JsonProperty("conversationGroupId")
    @Schema(description = "Conversation group ID")
    private String conversationGroupId;

    @JsonProperty("topic")
    @Schema(description = "Topic/subject of the message")
    private String topic;

    @JsonProperty("hasAttachments")
    @Schema(description = "Whether message has attachments")
    private Boolean hasAttachments;

    @JsonProperty("messageTimestamp")
    @Schema(description = "Parsed message timestamp")
    private LocalDateTime messageTimestamp;

    @JsonProperty("ingestedAt")
    @Schema(description = "When the message was ingested into the system", example = "2025-04-29T10:15:30.00Z")
    private Instant ingestedAt;

    @JsonProperty("permaLink")
    @Schema(description = "Permanent link to the message", example = "https://mail.google.com/mail/...")
    private String permaLink;

    @JsonProperty("relatedUsers")
    @Schema(description = "List of user IDs related to this message", example = "[\"U12345\", \"U67890\"]")
    private List<String> relatedUsers;
}