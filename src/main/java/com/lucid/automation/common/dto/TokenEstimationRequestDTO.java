package com.lucid.automation.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;

/**
 * DTO for token estimation request
 * Used to estimate token requirements for upcoming AI operations
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TokenEstimationRequestDTO implements Serializable {

    /**
     * The text content to estimate tokens for
     */
    private String content;

    /**
     * Type of AI operation (TEXT_QUERY, CONVERSATION_ENRICHMENT, etc.)
     */
    private String operationType;

    /**
     * Preferred AI provider (openai, gemini, etc.)
     */
    private String providerId;

    /**
     * Model to use for estimation (gpt-3.5-turbo, gpt-4, etc.)
     */
    private String model;
}
