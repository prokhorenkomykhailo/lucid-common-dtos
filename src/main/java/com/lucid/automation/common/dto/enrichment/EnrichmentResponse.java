package com.lucid.automation.common.dto.enrichment;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * DTO for AI enrichment response messages received from Kafka
 * Updated to match the new JSON structure from lucid-ai-routing-service
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class EnrichmentResponse {
    
    @JsonProperty("messageId")
    private String messageId;
    
    @JsonProperty("correlationId")
    private String correlationId;
    
    @JsonProperty("conversationId")
    private String conversationId;
    
    @JsonProperty("taskType")
    private String taskType;
    
    @JsonProperty("success")
    private boolean success;
    
    @JsonProperty("status")
    private String status;
    
    @JsonProperty("result")
    private ConversationEnrichment result;
    
    @JsonProperty("providerId")
    private String providerId;
    
    @JsonProperty("errorMessage")
    private String errorMessage;
    
    @JsonProperty("confidence")
    private double confidence;
    
    @JsonProperty("processedAt")
    private List<Integer> processedAt; // Changed to handle array format [2025, 6, 23, 6, 13, 4, 691431584]
    
    @JsonProperty("processingTimeMs")
    private long processingTimeMs;
    
    @JsonProperty("metadata")
    private Map<String, Object> metadata;
    
    @JsonProperty("tenantId")
    private String tenantId;
    
    @JsonProperty("tenantSchema")
    private String tenantSchema;
    
    @JsonProperty("userId")
    private String userId;

    @JsonProperty("deemergeUserId")
    private String deemergeUserId;

    @JsonProperty("deemergeUserName")
    private String deemergeUserName;

    @JsonProperty("teamId")
    private String teamId;
}
