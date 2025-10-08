package com.lucid.automation.common.dto.enrichment;

/**
 * Constants for source names in the system
 * Used to identify the origin platform of messages and content
 */
public final class SourceName {
    
    /** Slack messaging platform */
    public static final String SLACK = "SLACK";
    
    /** Gmail email platform */
    public static final String GMAIL = "GMAIL";
    
    /** Microsoft Outlook email platform */
    public static final String OUTLOOK = "OUTLOOK";
    
    /** Default source when none is specified */
    public static final String DEFAULT = SLACK;
    
    private SourceName() {
        // Prevent instantiation
    }
    
    /**
     * Normalize source name to uppercase standard format
     * @param source The source name to normalize
     * @return Normalized uppercase source name, or DEFAULT if null/empty
     */
    public static String normalize(String source) {
        if (source == null || source.trim().isEmpty()) {
            return DEFAULT;
        }
        return source.trim().toUpperCase();
    }
    
    /**
     * Validate if the given source is a known type
     * @param source The source to validate
     * @return true if the source matches a known type
     */
    public static boolean isValid(String source) {
        if (source == null) {
            return false;
        }
        String normalized = source.trim().toUpperCase();
        return SLACK.equals(normalized) || 
               GMAIL.equals(normalized) || 
               OUTLOOK.equals(normalized);
    }
}
