package com.lucid.automation.common.dto.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for user-channel relationship events from Kafka topics
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserChannelEventDTO {

    /**
     * Tenant ID
     */
    private String tenantId;

    /**
     * Tenant schema
     */
    private String tenantSchema;

    /**
     * User ID who triggered the event // deemergeUserId
     */
    private String userId;

    /**
     * Channel ID
     */
    private String channelId;

    /**
     * Channel name
     */
    private String channelName;

    /**
     * Team ID (Slack workspace ID)
     */
    private String teamId;

    /**
     * Team name (Slack workspace name)
     */
    private String teamName;

    /**
     * List of Slack users in this channel
     */
    private List<SlackUserInfo> slackUsers;

    /**
     * Event timestamp
     */
    private LocalDateTime timestamp;

    /**
     * Event type (e.g., CREATE, UPDATE, DELETE)
     */
    private String eventType;

    /**
     * Nested DTO for Slack user information
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SlackUserInfo {
        /**
         * Slack user ID
         */
        private String slackUserId;

        /**
         * Slack user name/display name
         */
        private String slackUserName;
    }
}
