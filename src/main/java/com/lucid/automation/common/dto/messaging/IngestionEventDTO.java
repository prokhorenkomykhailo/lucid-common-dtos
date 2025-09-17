package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Common DTO for publishing messages to Kafka for AI processing
 * Used across multiple services for message ingestion events
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IngestionEventDTO {

    @JsonProperty("tenantId")
    private String tenantId;

    @JsonProperty("tenantSchema")
    private String tenantSchema;

    @JsonProperty("deemergeUserId")
    private String deemergeUserId;

    @JsonProperty("deemergeUserName")
    private String deemergeUserName;

    @JsonProperty("metadata")
    private MetadataDTO metadata;

    @JsonProperty("message")
    private MessageDTO message;

    @JsonProperty("user")
    private SlackUserDTO user;

    @JsonProperty("ingestedAt")
    private Instant ingestedAt;

    @JsonProperty("forceEnrichment")
    @Builder.Default
    private Boolean forceEnrichment = false;
}
