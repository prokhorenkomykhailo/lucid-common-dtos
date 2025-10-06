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

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Universal message DTO for all ingestion platforms (Slack, Gmail, etc.).
 * Combines fields from MessageDTO and GmailMessage into a single unified structure.
 *
 * Platform-specific fields are nullable and only populated based on the source platform.
 * Common fields (text, ts, threadTs) are standardized across all platforms.
 *
 * @author vudu
 * @since 2025-10-02 - Created unified message DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Universal message information for all platforms (Slack, Gmail)")
public class IngestionMessageDTO {

    // ==================== Common Fields (All Platforms) ====================

    /**
     * Message unique identifier.
     * For Slack: message ID or ts
     * For Gmail: Gmail message ID
     */
    @JsonProperty("id")
    @Schema(description = "Message unique identifier", example = "1234567890.123456")
    private String id;

    /**
     * Timestamp string from source system (universal).
     * Format varies by platform but represents message creation time.
     */
    @JsonProperty("ts")
    @Schema(description = "Timestamp string from source system", example = "1234567890.123456")
    private String ts;

    /**
     * Message text content (universal).
     */
    @JsonProperty("text")
    @Schema(description = "Message text content", example = "Hello, this is a message")
    private String text;

    /**
     * Source platform identifier.
     * Valid values: "SLACK", "GMAIL"
     */
    @JsonProperty("source")
    @Schema(description = "Source platform",
            example = PlatformConstants.SLACK,
            allowableValues = {PlatformConstants.SLACK, PlatformConstants.GMAIL})
    @Builder.Default
    private String source = PlatformConstants.SLACK;  // Default for backward compatibility

    /**
     * Message type (universal).
     * For Slack: "message", "app_mention", etc.
     * For Gmail: MessageType enum
     */
    @JsonProperty("type")
    @Schema(description = "Message type")
    private String type;

    /**
     * Thread identifier for threaded conversations (universal).
     * For Slack: parent message ts
     * For Gmail: thread ID
     */
    @JsonProperty("threadTs")
    @Schema(description = "Thread identifier for threaded messages")
    private String threadTs;

    /**
     * Conversation group ID (universal).
     */
    @JsonProperty("conversationGroupId")
    @Schema(description = "Conversation group ID")
    private String conversationGroupId;

    /**
     * Topic or subject of the message (universal).
     * For Slack: channel topic or thread subject
     * For Gmail: email subject line
     */
    @JsonProperty("topic")
    @Schema(description = "Topic/subject of the message", example = "Project Discussion")
    private String topic;

    /**
     * Whether message has attachments (universal).
     */
    @JsonProperty("hasAttachments")
    @Schema(description = "Whether message has attachments", example = "true")
    private Boolean hasAttachments;

    /**
     * Parsed message timestamp (universal).
     */
    @JsonProperty("messageTimestamp")
    @Schema(description = "Parsed message timestamp")
    private LocalDateTime messageTimestamp;

    /**
     * When the message was ingested into the system (universal).
     */
    @JsonProperty("ingestedAt")
    @Schema(description = "When message was ingested", example = "2025-10-02T10:15:30Z")
    private Instant ingestedAt;

    /**
     * Permanent link to the message (universal).
     */
    @JsonProperty("permaLink")
    @Schema(description = "Permanent link to the message")
    private String permaLink;

    /**
     * List of user IDs related to this message (universal).
     */
    @JsonProperty("relatedUsers")
    @Schema(description = "List of user IDs related to this message")
    private List<String> relatedUsers;

    // ==================== Workspace/Team Identification ====================

    /**
     * Unified workspace/team identifier.
     * For Slack: teamId (T-prefixed, e.g., T1234567890)
     * For Gmail: email domain (e.g., "example.com") or "gmail.com" for personal
     *
     * CRITICAL: This field enables cross-platform user identification.
     */
    @JsonProperty("workspaceId")
    @Schema(description = "Unified workspace/team identifier", example = "T1234567890")
    private String workspaceId;

    /**
     * Workspace/team name.
     * For Slack: team name
     * For Gmail: organization name or email domain
     */
    @JsonProperty("workspaceName")
    @Schema(description = "Workspace/team name", example = "My Company")
    private String workspaceName;

    /**
     * Tenant ID for multi-tenant support.
     */
    @JsonProperty("tenantId")
    @Schema(description = "Tenant ID", example = "tenant_abc123")
    private String tenantId;

    /**
     * Tenant database schema.
     */
    @JsonProperty("tenantSchema")
    @Schema(description = "Tenant database schema", example = "tenant_abc123_schema")
    private String tenantSchema;

    /**
     * Deemerge internal user ID.
     */
    @JsonProperty("deemergeId")
    @Schema(description = "Deemerge internal user ID", example = "user_123")
    private String deemergeId;

    /**
     * Deemerge user display name.
     */
    @JsonProperty("deemergeName")
    @Schema(description = "Deemerge user display name", example = "John Doe")
    private String deemergeName;

    // ==================== Slack-Specific Fields ====================

    /**
     * Slack team/workspace ID (T-prefixed).
     * Only populated for Slack messages.
     */
    @JsonProperty("teamId")
    @Schema(description = "Slack team/workspace ID", example = "T1234567890")
    private String teamId;

    /**
     * Slack team/workspace name.
     * Only populated for Slack messages.
     */
    @JsonProperty("teamName")
    @Schema(description = "Slack team/workspace name", example = "My Team")
    private String teamName;

    /**
     * Slack channel ID (C-prefixed).
     * Only populated for Slack messages.
     */
    @JsonProperty("channelId")
    @Schema(description = "Slack channel ID", example = "C1234567890")
    private String channelId;

    /**
     * Slack channel name.
     * Only populated for Slack messages.
     */
    @JsonProperty("channelName")
    @Schema(description = "Slack channel name", example = "general")
    private String channelName;

    /**
     * Slack user ID who sent the message.
     * Only populated for Slack messages.
     */
    @JsonProperty("user")
    @Schema(description = "Slack user ID of message sender", example = "U1234567890")
    private String user;

    /**
     * Slack username of message sender.
     * Only populated for Slack messages.
     */
    @JsonProperty("username")
    @Schema(description = "Username of message sender", example = "john.doe")
    private String username;

    /**
     * Slack message subtype.
     * Only populated for Slack messages.
     */
    @JsonProperty("subtype")
    @Schema(description = "Slack message subtype", example = "bot_message")
    private String subtype;

    /**
     * Client-side message ID (Slack).
     * Only populated for Slack messages.
     */
    @JsonProperty("clientMsgId")
    @Schema(description = "Client-side message ID")
    private String clientMsgId;

    /**
     * Purpose or context (Slack).
     * Only populated for Slack messages.
     */
    @JsonProperty("purpose")
    @Schema(description = "Purpose or context")
    private String purpose;

    /**
     * Number of replies (Slack threads).
     * Only populated for Slack messages.
     */
    @JsonProperty("replyCount")
    @Schema(description = "Number of replies", example = "5")
    private Integer replyCount;

    /**
     * Users who replied (Slack threads).
     * Only populated for Slack messages.
     */
    @JsonProperty("replyUsers")
    @Schema(description = "Users who replied")
    private List<String> replyUsers;

    /**
     * Count of users who replied (Slack threads).
     * Only populated for Slack messages.
     */
    @JsonProperty("replyUsersCount")
    @Schema(description = "Count of users who replied", example = "3")
    private Integer replyUsersCount;

    /**
     * Latest reply timestamp (Slack threads).
     * Only populated for Slack messages.
     */
    @JsonProperty("latestReply")
    @Schema(description = "Latest reply timestamp")
    private String latestReply;

    // ==================== Gmail-Specific Fields ====================

    /**
     * Gmail message type enum.
     * Only populated for Gmail messages.
     */
    @JsonProperty("gmailMessageType")
    @Schema(description = "Gmail message type")
    private MessageType gmailMessageType;

    // ==================== Helper Methods ====================

    /**
     * Check if this is a Slack message.
     * Helper method - excluded from JSON serialization.
     *
     * @return true if source is "SLACK"
     */
    @com.fasterxml.jackson.annotation.JsonIgnore
    public boolean isSlackMessage() {
        return PlatformConstants.SLACK.equalsIgnoreCase(source);
    }

    /**
     * Check if this is a Gmail message.
     * Helper method - excluded from JSON serialization.
     *
     * @return true if source is "GMAIL"
     */
    @com.fasterxml.jackson.annotation.JsonIgnore
    public boolean isGmailMessage() {
        return PlatformConstants.GMAIL.equalsIgnoreCase(source);
    }

    /**
     * Get unified workspace ID for cross-platform compatibility.
     * Priority: workspaceId > teamId > extract from email domain
     *
     * CRITICAL: Used by UserService to create User IDs.
     * Helper method - excluded from JSON serialization.
     *
     * @return Best available workspace identifier
     */
    @com.fasterxml.jackson.annotation.JsonIgnore
    public String getBestWorkspaceId() {
        if (workspaceId != null && !workspaceId.isEmpty()) {
            return workspaceId;
        }
        if (teamId != null && !teamId.isEmpty()) {
            return teamId;
        }
        // Fallback for Gmail without explicit workspaceId
        if (isGmailMessage()) {
            return "gmail-default-workspace";
        }
        return "default-workspace";
    }

    /**
     * Get best available workspace name.
     * Priority: workspaceName > teamName > null
     *
     * Helper method - excluded from JSON serialization.
     *
     * @return Best available workspace name or null
     */
    @com.fasterxml.jackson.annotation.JsonIgnore
    public String getBestWorkspaceName() {
        if (workspaceName != null && !workspaceName.isEmpty()) {
            return workspaceName;
        }
        if (teamName != null && !teamName.isEmpty()) {
            return teamName;
        }
        return null;
    }

    /**
     * Get team/workspace ID with fallback logic (legacy compatibility).
     * Delegates to getBestWorkspaceId().
     *
     * IMPORTANT: This method is annotated with @JsonIgnore to prevent overriding
     * the Lombok-generated getTeamId() during JSON serialization. The teamId field
     * itself will still be serialized normally.
     *
     * @return Workspace identifier with fallback logic
     */
    @com.fasterxml.jackson.annotation.JsonIgnore
    public String getTeamIdWithFallback() {
        return getBestWorkspaceId();
    }
}
