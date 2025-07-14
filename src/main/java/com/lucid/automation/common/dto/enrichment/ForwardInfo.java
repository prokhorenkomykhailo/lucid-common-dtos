package com.lucid.automation.common.dto.enrichment;

public record ForwardInfo(
    String channel,
    String to,
    String subject,
    String body
) {}
