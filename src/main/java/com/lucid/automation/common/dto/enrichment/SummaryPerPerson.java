package com.lucid.automation.common.dto.enrichment;

import java.time.LocalDateTime;
import java.util.List;

public record SummaryPerPerson(
    String id,
    String username,
    String displayName,
    String imageUrl,
    String summary,
    Integer messageCount,
    LocalDateTime firstMessageDate,
    LocalDateTime lastMessageDate,
    List<String> keyContributions,
    List<String> actionItems
) {}
