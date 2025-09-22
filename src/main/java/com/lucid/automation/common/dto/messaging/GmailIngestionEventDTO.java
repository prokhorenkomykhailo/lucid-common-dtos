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
 * DTO for Gmail ingestion events published to Kafka for AI processing
 * Used by Gmail ingestion service to publish messages for AI routing
 *
 * @author vudu
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GmailIngestionEventDTO {

    @JsonProperty("tenantId")
    private String tenantId;

    @JsonProperty("tenantSchema")
    private String tenantSchema;

    @JsonProperty("deemergeUserId")
    private String deemergeUserId;

    @JsonProperty("deemergeUserName")
    private String deemergeUserName;

    @JsonProperty("metadata")
    private GmailMetadata metadata;

    @JsonProperty("message")
    private GmailMessage message;

    @JsonProperty("user")
    private GmailUserDTO user;

    @JsonProperty("ingestedAt")
    private Instant ingestedAt;

    @JsonProperty("forceEnrichment")
    @Builder.Default
    private Boolean forceEnrichment = false;
}