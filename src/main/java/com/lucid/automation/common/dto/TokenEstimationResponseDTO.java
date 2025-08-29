package com.lucid.automation.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;

/**
 * DTO for token estimation response
 * Contains estimated token usage and sufficiency information
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TokenEstimationResponseDTO implements Serializable {

    /**
     * Estimated input tokens required
     */
    private int estimatedInputTokens;

    /**
     * Estimated output tokens that will be generated
     */
    private int estimatedOutputTokens;

    /**
     * Total estimated tokens (input + output)
     */
    private int estimatedTotalTokens;

    /**
     * Whether the tenant has sufficient tokens for this operation
     */
    private boolean sufficient;

    /**
     * Estimated cost for this operation (if available)
     */
    private Double estimatedCost;

    /**
     * Provider that will be used for this operation
     */
    private String selectedProvider;

    /**
     * Model that will be used for estimation
     */
    private String model;

    /**
     * Additional information or warnings
     */
    private String message;
}
