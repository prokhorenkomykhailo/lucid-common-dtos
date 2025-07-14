package com.lucid.automation.common.dto.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Slack message sending response
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlackSendMessageResponseDTO {

    /**
     * Whether the message was sent successfully
     */
    private boolean success;

    /**
     * The timestamp of the sent message (if successful)
     */
    private String messageTs;

    /**
     * The recipient ID where the message was sent
     */
    private String recipientId;

    /**
     * The recipient name
     */
    private String recipientName;

    /**
     * The channel ID where the message was sent (Slack specific)
     */
    private String slackChannelId;

    /**
     * The channel name where the message was sent (Slack specific)
     */
    private String slackChannelName;

    /**
     * The thread timestamp if this was a thread reply
     */
    private String threadTs;

    /**
     * Error message if the sending failed
     */
    private String errorMessage;

    /**
     * Additional metadata about the sent message
     */
    private String metadata;

    /**
     * Message ID from Slack (same as messageTs)
     */
    private String platformMessageId;

    /**
     * Creates a successful Slack response
     */
    public static SlackSendMessageResponseDTO success(String messageTs, String recipientId, String recipientName) {
        return SlackSendMessageResponseDTO.builder()
                .success(true)
                .messageTs(messageTs)
                .recipientId(recipientId)
                .recipientName(recipientName)
                .platformMessageId(messageTs)
                .build();
    }

    /**
     * Creates a successful Slack response with channel details
     */
    public static SlackSendMessageResponseDTO successSlack(String messageTs, String slackChannelId, String slackChannelName, String threadTs) {
        return SlackSendMessageResponseDTO.builder()
                .success(true)
                .messageTs(messageTs)
                .recipientId(slackChannelId)
                .slackChannelId(slackChannelId)
                .slackChannelName(slackChannelName)
                .threadTs(threadTs)
                .platformMessageId(messageTs)
                .build();
    }

    /**
     * Creates an error response
     */
    public static SlackSendMessageResponseDTO error(String recipientId, String errorMessage) {
        return SlackSendMessageResponseDTO.builder()
                .success(false)
                .recipientId(recipientId)
                .errorMessage(errorMessage)
                .build();
    }
}