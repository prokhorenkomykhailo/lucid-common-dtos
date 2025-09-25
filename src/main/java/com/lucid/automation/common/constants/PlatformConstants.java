package com.lucid.automation.common.constants;

/**
 * Platform constants for external service integrations
 * Used across all services for consistent platform identification
 *
 * @author vudu
 */
public final class PlatformConstants {

    private PlatformConstants() {
        // Utility class, no instantiation
    }

    /**
     * Slack platform identifier
     */
    public static final String SLACK = "slack";

    /**
     * Gmail platform identifier
     */
    public static final String GMAIL = "gmail";

    /**
     * Outlook platform identifier
     */
    public static final String OUTLOOK = "outlook";

    /**
     * Microsoft Teams platform identifier
     */
    public static final String TEAMS = "teams";
}