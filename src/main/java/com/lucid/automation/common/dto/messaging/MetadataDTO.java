package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO for message metadata in Kafka messages
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetadataDTO {
    
    @JsonProperty("channelName")
    private String channelName;
    
    @JsonProperty("channelType")
    private String channelType;
    
    @JsonProperty("workspaceName")
    private String workspaceName;
    
    @JsonProperty("isThreadMessage")
    private boolean isThreadMessage;
    
    @JsonProperty("hasAttachments")
    private boolean hasAttachments;
    
    @JsonProperty("mentionedUsers")
    private String[] mentionedUsers;
    
    @JsonProperty("hasReactions")
    private boolean hasReactions;
    
    @JsonProperty("messageLength")
    private int messageLength;
    
    @JsonProperty("containsUrls")
    private boolean containsUrls;
    
    @JsonProperty("priority")
    private MessagePriority priority;
    
    @JsonProperty("source")
    private String source;
    
    @JsonProperty("oldestTs")
    private String oldestTs;
    
    @JsonProperty("additionalAttributes")
    private Map<String, Object> additionalAttributes;
    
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
