package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

/**
 * Unified metadata DTO for all ingestion platforms (Slack, Gmail, etc.).
 * Contains both common fields and platform-specific fields.
 * Platform-specific fields are nullable and only populated for relevant platforms.
 *
 * @author vudu
 * @since 2025-10-03 - Unified Gmail and Slack metadata into single DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetadataDTO {

    // ==================== Common Fields (All Platforms) ====================

    @JsonProperty("channelName")
    private String channelName;

    @JsonProperty("channelType")
    private String channelType;

    @JsonProperty("workspaceName")
    private String workspaceName;

    @JsonProperty("isThreadMessage")
    private Boolean isThreadMessage;

    @JsonProperty("hasAttachments")
    private Boolean hasAttachments;

    @JsonProperty("mentionedUsers")
    private String[] mentionedUsers;

    @JsonProperty("hasReactions")
    private Boolean hasReactions;

    @JsonProperty("messageLength")
    private Integer messageLength;

    @JsonProperty("containsUrls")
    private Boolean containsUrls;

    @JsonProperty("priority")
    private MessagePriority priority;

    @JsonProperty("source")
    private String source;

    @JsonProperty("oldestTs")
    private String oldestTs;

    @JsonProperty("additionalAttributes")
    private Map<String, Object> additionalAttributes;

    // ==================== Gmail-Specific Fields ====================
    // These fields are only populated for Gmail messages

    /**
     * Gmail recipient addresses (To field)
     */
    @JsonProperty("to")
    private String to;

    /**
     * Gmail CC addresses
     */
    @JsonProperty("cc")
    private String cc;

    /**
     * Gmail BCC addresses
     */
    @JsonProperty("bcc")
    private String bcc;

    /**
     * Gmail message ID (internal Gmail identifier)
     */
    @JsonProperty("gmailMessageId")
    private String gmailMessageId;

    /**
     * Gmail thread ID
     */
    @JsonProperty("threadId")
    private String threadId;

    /**
     * Gmail history ID (for sync operations)
     */
    @JsonProperty("historyId")
    private Long historyId;

    /**
     * Gmail internal date (when message was received by Gmail servers)
     */
    @JsonProperty("internalDate")
    private Instant internalDate;

    /**
     * RFC 2822 Message-ID header
     */
    @JsonProperty("rfcMessageId")
    private String rfcMessageId;

    /**
     * Gmail sender address (From field)
     */
    @JsonProperty("from")
    private String from;

    /**
     * Gmail subject line
     */
    @JsonProperty("subject")
    private String subject;

    /**
     * Enum defining message priority levels
     */
    public enum MessagePriority {
        LOW,
        NORMAL,
        HIGH,
        URGENT
    }
}
