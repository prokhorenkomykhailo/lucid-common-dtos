package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Common Message DTO used across Lucid services for representing chat messages
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "Common message representation")
public class MessageDTO {
    
    @JsonProperty("id")
    @Schema(description = "Message ID")
    private String id;
    
    @JsonProperty("ts")
    @Schema(description = "Timestamp string from source system")
    private String ts;
    
    @JsonProperty("teamId")
    @Schema(description = "Team/Workspace ID")
    private String teamId;
    
    @JsonProperty("teamName")
    @Schema(description = "Team/Workspace name")
    private String teamName;
    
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
    
    @JsonProperty("channelId")
    @Schema(description = "Channel ID")
    private String channelId;
    
    @JsonProperty("channelName")
    @Schema(description = "Channel name")
    private String channelName;
    
    @JsonProperty("user")
    @Schema(description = "User ID of message sender")
    private String user;
    
    @JsonProperty("username")
    @Schema(description = "Username of message sender")
    private String username;
    
    @JsonProperty("text")
    @Schema(description = "Message text content")
    private String text;
    
    @JsonProperty("source")
    @Schema(description = "Source platform of the message", example = "slack")
    @Builder.Default
    private String source = "slack";
    
    @JsonProperty("type")
    @Schema(description = "Message type")
    private String type;
    
    @JsonProperty("subtype")
    @Schema(description = "Message subtype")
    private String subtype;
    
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
    
    @JsonProperty("purpose")
    @Schema(description = "Purpose or context")
    private String purpose;
    
    @JsonProperty("replyCount")
    @Schema(description = "Number of replies")
    private Integer replyCount;
    
    @JsonProperty("replyUsers")
    @Schema(description = "Users who replied")
    private List<String> replyUsers;
    
    @JsonProperty("replyUsersCount")
    @Schema(description = "Count of users who replied")
    private Integer replyUsersCount;
    
    @JsonProperty("latestReply")
    @Schema(description = "Latest reply timestamp")
    private String latestReply;
    
    @JsonProperty("hasAttachments")
    @Schema(description = "Whether message has attachments")
    private Boolean hasAttachments;
    
    @JsonProperty("messageTimestamp")
    @Schema(description = "Parsed message timestamp")
    private LocalDateTime messageTimestamp;
    
    @JsonProperty("ingestedAt")
    @Schema(description = "When the message was ingested into the system", example = "2025-04-29T10:15:30.00Z")
    private java.time.Instant ingestedAt;
    
    @JsonProperty("relatedUsers")
    @Schema(description = "List of user IDs related to this message", example = "[\"U12345\", \"U67890\"]")
    private List<String> relatedUsers;
    
    @JsonProperty("permaLink")
    @Schema(description = "Permanent link to the message", example = "https://workspace.slack.com/archives/C12345/p1234567890123456")
    private String permaLink;
}
