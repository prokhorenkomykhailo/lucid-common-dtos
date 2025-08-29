package com.lucid.automation.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for token quota information response
 * Contains detailed information about token availability, usage, and limits
 * Used for consistent token quota communication across all services
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TokenQuotaResponseDTO implements Serializable {

    /**
     * Whether tokens are available for processing (usedTokens < totalTokens)
     */
    private boolean available;

    /**
     * Total token quota allocated to the tenant
     */
    private long totalTokens;

    /**
     * Number of tokens already consumed by the tenant
     */
    private long usedTokens;

    /**
     * Number of tokens remaining (totalTokens - usedTokens)
     */
    private long remainingTokens;

    /**
     * Usage percentage (usedTokens / totalTokens * 100)
     */
    private double usagePercentage;

    /**
     * Subscription plan type (BASIC, PRO, ENTERPRISE, etc.)
     */
    private String planType;

    /**
     * Subscription status (ACTIVE, CANCELLED, ERROR, etc.)
     */
    private String subscriptionStatus;

    /**
     * When the quota period started (usually beginning of current month)
     */
    private Instant periodStart;

    /**
     * When the quota period ends (usually end of current month)
     */
    private Instant periodEnd;

    /**
     * Timestamp when this quota information was calculated
     */
    private Instant timestamp;

    /**
     * Additional message for context (warnings, notifications, etc.)
     */
    private String message;

    /**
     * Check if usage is approaching the limit (>= 80%)
     */
    public boolean isNearingLimit() {
        return usagePercentage >= 80.0;
    }

    /**
     * Check if usage is at critical level (>= 90%)
     */
    public boolean isCriticalUsage() {
        return usagePercentage >= 90.0;
    }

    /**
     * Check if quota is fully exhausted (>= 100%)
     */
    public boolean isQuotaExhausted() {
        return usagePercentage >= 100.0;
    }
}
