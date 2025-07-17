package com.lucid.automation.common.dto.enrichment;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public record TopicEnrichment(
    String title,
    String shortSummary,
    String fullSummary,
    String suggestedAction,
    String clientOrSupplier,
    @JsonDeserialize(using = LocalDateTimeArrayDeserializer.class)
    @JsonSerialize(using = LocalDateTimeArraySerializer.class)
    LocalDateTime deadline,
    UrgencyLevel urgency,
    String category,
    String subCategory,
    @JsonDeserialize(using = LocalDateTimeArrayDeserializer.class)
    @JsonSerialize(using = LocalDateTimeArraySerializer.class)
    LocalDateTime startTime,
    @JsonDeserialize(using = LocalDateTimeArrayDeserializer.class)
    @JsonSerialize(using = LocalDateTimeArraySerializer.class)
    LocalDateTime endTime,
    String periodStartDate,
    String periodEndDate,
    String latestMessageDate,
    @JsonDeserialize(using = LocalDateTimeArrayDeserializer.class)
    @JsonSerialize(using = LocalDateTimeArraySerializer.class)
    LocalDateTime lastUpdated,
    List<EnrichmentUserDTO> peopleInvolved,
    List<SummaryPerPerson> summaryPerPerson,
    Map<String, String> lastMessageDatePerPerson,
    List<SuggestedReply> suggestedReplies,
    ForwardInfo suggestedForwardRecipient
) {}
