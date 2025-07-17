package com.lucid.automation.common.dto.enrichment;

/**
 * DTO representing a source reference in topic enrichment
 * Contains a permalink to the source, a short text description, and the source name
 */
public record SourceDTO(
    String permaLink,
    String shortText,
    String name
) {}
