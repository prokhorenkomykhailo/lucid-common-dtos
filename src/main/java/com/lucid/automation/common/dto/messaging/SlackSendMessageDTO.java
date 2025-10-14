package com.lucid.automation.common.dto.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO for sending messages to Slack
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlackSendMessageDTO {

    @NotBlank(message = "Recipient ID is required")
    private String recipientId;

    private String recipientName;

    @NotBlank(message = "Team ID is required")
    private String teamId;

    private String tenantId;

    private String deemergeUserId;

    /**
     * Correlation ID for tracking message delivery
     */
    private String correlationId;

    /**
     * Message delivery method (always "SLACK" for this DTO)
     */
    private String via;

    // Slack-specific fields
    private String slackChannelId;
    private String slackChannelName;

    @NotBlank(message = "Message text is required")
    @Size(max = 4000, message = "Message text cannot exceed 4000 characters")
    private String text;

    /**
     * Optional: Thread timestamp for sending as a thread reply (Slack)
     * If null or empty, the message will be sent as a new message in the channel
     */
    private String threadTs;

    /**
     * Optional: Topic ID to track which topic this message is replying/forwarding from
     */
    private String topicId;

    /**
     * Optional: Blocks JSON for formatted messages (Slack)
     * If provided, this will be used for rich formatting
     */
    private String blocks;

    /**
     * Optional: Message type indicator
     */
    @Builder.Default
    private MessageType messageType = MessageType.SIMPLE;

    /**
     * Optional: Priority level
     */
    @Builder.Default
    private Priority priority = Priority.NORMAL;

    public enum MessageType {
        SIMPLE,     // Simple text message
        FORMATTED,  // Message with blocks/formatting (Slack)
        THREAD_REPLY // Reply to a thread
    }

    public enum Priority {
        LOW,
        NORMAL,
        HIGH,
        URGENT
    }
}
