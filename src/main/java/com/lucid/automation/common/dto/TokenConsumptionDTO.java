package com.lucid.automation.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.Instant;
import java.util.Map;

/**
 * DTO for reporting token consumption events to Kafka.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenConsumptionDTO implements Serializable {
    private String providerId;
    private String operation;
    private String userId;
    private String tenantId;
    private int inputTokens;
    private int outputTokens;
    private int totalTokens;
    private Instant timestamp;
    private Double cost;
    private Map<String, Object> metadata;
}
