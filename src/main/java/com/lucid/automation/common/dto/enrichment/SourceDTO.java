package com.lucid.automation.common.dto.enrichment;

/**
 * DTO representing a source reference in topic enrichment
 * Contains a permalink to the source and a short text description
 */
public record SourceDTO(
    String permaLink,
    String shortText
) {}
