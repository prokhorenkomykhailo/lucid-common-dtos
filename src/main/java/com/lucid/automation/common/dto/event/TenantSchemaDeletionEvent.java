package com.lucid.automation.common.dto.event;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Event DTO for tenant schema deletion requests
 * Published to Kafka when a tenant schema needs to be deleted
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TenantSchemaDeletionEvent {

    @JsonProperty("eventId")
    private String eventId;

    @JsonProperty("tenantId")
    private String tenantId;

    @JsonProperty("schemaName")
    private String schemaName;

    @JsonProperty("requestedBy")
    private String requestedBy;

    @JsonProperty("eventType")
    private String eventType;

    @JsonProperty("timestamp")
    private Instant timestamp;

    @JsonProperty("cascade")
    @Builder.Default
    private Boolean cascade = true;

    @JsonProperty("backup")
    @Builder.Default
    private Boolean backup = true;

    @JsonProperty("retry")
    @Builder.Default
    private Integer retry = 0;

    @JsonProperty("maxRetries")
    @Builder.Default
    private Integer maxRetries = 3;

    /**
     * Creates a new tenant schema deletion event
     */
    public static TenantSchemaDeletionEvent create(String tenantId, String schemaName, String requestedBy) {
        return TenantSchemaDeletionEvent.builder()
                .eventId(java.util.UUID.randomUUID().toString())
                .tenantId(tenantId)
                .schemaName(schemaName)
                .requestedBy(requestedBy)
                .eventType("TENANT_SCHEMA_DELETION_REQUESTED")
                .timestamp(Instant.now())
                .build();
    }
}
