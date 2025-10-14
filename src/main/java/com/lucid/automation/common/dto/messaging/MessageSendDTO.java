package com.lucid.automation.common.dto.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;

/**
 * Generic DTO for sending messages via different channels (Slack, Email, etc.)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageSendDTO {

    @NotNull(message = "Message delivery method is required")
    private MessageVia via;

    @NotBlank(message = "Recipient ID is required")
    private String recipientId;

    private String recipientName;

    @NotBlank(message = "Team ID is required")
    private String teamId;


    private String tenantId;

    private String deemergeUserId;

    @NotBlank(message = "Message text is required")
    @Size(max = 4000, message = "Message text cannot exceed 4000 characters")
    private String text;

    // Slack-specific fields
    private String slackChannelId;
    private String slackChannelName;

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

    // Email-specific fields
    @Email(message = "Invalid email format")
    private String emailAddress;

    private String emailSubject;

    /**
     * Optional: Email content type (HTML or PLAIN)
     */
    @Builder.Default
    private EmailContentType emailContentType = EmailContentType.PLAIN;

    /**
     * Optional: Email CC recipients (comma-separated)
     */
    private String emailCc;

    /**
     * Optional: Email BCC recipients (comma-separated)
     */
    private String emailBcc;

    /**
     * Optional: Gmail message ID for reply/forward operations
     * Required when messageType is THREAD_REPLY or FORWARD and via is EMAIL
     */
    private String messageId;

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

    public enum MessageVia {
        SLACK,
        GMAIL,
        EMAIL,
        OUTLOOK
    }

    public enum MessageType {
        SIMPLE,         // Simple text message
        FORMATTED,      // Message with blocks/formatting (Slack) or HTML (Email)
        THREAD_REPLY,   // Reply to a thread (Slack) or reply to email
        FORWARD         // Forward message
    }

    public enum Priority {
        LOW,
        NORMAL,
        HIGH,
        URGENT
    }

    public enum EmailContentType {
        PLAIN,
        HTML
    }

    /**
     * Validation helper method to check if required fields for Slack are present
     */
    public boolean hasValidSlackFields() {
        return via == MessageVia.SLACK &&
               slackChannelId != null && !slackChannelId.trim().isEmpty();
    }

    /**
     * Validation helper method to check if required fields for Email are present
     */
    public boolean hasValidEmailFields() {
        // Accept GMAIL, EMAIL, or OUTLOOK
        if (via != MessageVia.GMAIL && via != MessageVia.EMAIL && via != MessageVia.OUTLOOK) {
            return false;
        }

        // For reply/forward operations, messageId is required
        if ((messageType == MessageType.THREAD_REPLY || messageType == MessageType.FORWARD) &&
            (messageId == null || messageId.trim().isEmpty())) {
            return false;
        }

        return emailAddress != null && !emailAddress.trim().isEmpty() &&
               emailSubject != null && !emailSubject.trim().isEmpty();
    }

    /**
     * Helper method to check if this is an email-based message (any email provider)
     */
    public boolean isEmailMessage() {
        return via == MessageVia.GMAIL || via == MessageVia.EMAIL || via == MessageVia.OUTLOOK;
    }

    /**
     * Convert to SlackSendMessageDTO for backward compatibility
     */
    public SlackSendMessageDTO toSlackSendMessageDTO() {
        return toSlackSendMessageDTO(null);
    }

    /**
     * Convert to SlackSendMessageDTO with correlation ID
     */
    public SlackSendMessageDTO toSlackSendMessageDTO(String correlationId) {
        if (via != MessageVia.SLACK) {
            throw new IllegalArgumentException("Cannot convert non-Slack message to SlackSendMessageDTO. Via: " + via);
        }

        return SlackSendMessageDTO.builder()
                .recipientId(recipientId)
                .recipientName(recipientName)
                .teamId(teamId)
                .tenantId(tenantId)
                .deemergeUserId(deemergeUserId)
                .correlationId(correlationId)
                .via("SLACK")
                .slackChannelId(slackChannelId)
                .slackChannelName(slackChannelName)
                .text(text)
                .threadTs(threadTs)
                .topicId(topicId)
                .blocks(blocks)
                .messageType(SlackSendMessageDTO.MessageType.valueOf(messageType.name()))
                .priority(SlackSendMessageDTO.Priority.valueOf(priority.name()))
                .build();
    }
}
