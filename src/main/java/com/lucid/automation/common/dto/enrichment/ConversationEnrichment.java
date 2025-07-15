package com.lucid.automation.common.dto.enrichment;

import java.util.List;
import java.util.Map;

/**
 * Record representing conversation enrichment result
 * Aligned with ConversationEnrichment from lucid-ai-routing-service
 */
public record ConversationEnrichment(
    List<TopicEnrichment> topics,
    List<Object> participants,
    List<Object> messages,
    Map<String, Object> metadata
) {}
