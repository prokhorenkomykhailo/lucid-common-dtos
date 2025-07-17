package com.lucid.automation.common.dto.enrichment;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.time.LocalDateTime;
import java.util.List;

public record SummaryPerPerson(
    String id,
    String username,
    String displayName,
    String imageUrl,
    String summary,
    Integer messageCount,
    @JsonDeserialize(using = LocalDateTimeArrayDeserializer.class)
    @JsonSerialize(using = LocalDateTimeArraySerializer.class)
    LocalDateTime firstMessageDate,
    @JsonDeserialize(using = LocalDateTimeArrayDeserializer.class)
    @JsonSerialize(using = LocalDateTimeArraySerializer.class)
    LocalDateTime lastMessageDate,
    List<String> keyContributions,
    List<String> actionItems,
    List<SourceDTO> sources
) {}
