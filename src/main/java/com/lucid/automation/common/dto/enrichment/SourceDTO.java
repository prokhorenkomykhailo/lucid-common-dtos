package com.lucid.automation.common.dto.enrichment;

/**
 * DTO representing a source reference in topic enrichment.
 * Contains a permalink to the source, a short text description, and the source platform name.
 *
 * @param permaLink Permanent link to the original message (e.g., Slack permalink)
 * @param shortText Short preview text showing the message content (e.g., "John Doe: Hello world...")
 * @param name Source platform name (e.g., "SLACK", "GMAIL", "OUTLOOK")
 *             Should use constants from {@link SourceName}
 *             Defaults to "SLACK" if not specified
 *
 * @see SourceName
 * @author vudu
 */
public record SourceDTO(
    String permaLink,
    String shortText,
    String name
) {}
