package com.lucid.automation.common.dto.enrichment;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public record TopicEnrichment(
    String title,
    String shortSummary,
    String fullSummary,
    String suggestedAction,
    String clientOrSupplier,
    String source,
    LocalDateTime deadline,
    UrgencyLevel urgency,
    String category,
    String subCategory,
    LocalDateTime startTime,
    LocalDateTime endTime,
    String periodStartDate,
    String periodEndDate,
    String latestMessageDate,
    List<EnrichmentUserDTO> peopleInvolved,
    List<SummaryPerPerson> summaryPerPerson,
    Map<String, String> lastMessageDatePerPerson,
    List<SuggestedReply> suggestedReplies,
    ForwardInfo suggestedForwardRecipient
) {}
