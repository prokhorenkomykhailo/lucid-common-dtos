package com.lucid.automation.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;

/**
 * Request DTO for schema deletion operations.
 * Used for internal schema deletion requests between services.
 * This DTO provides safety controls and audit tracking for schema deletion operations.
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SchemaDeletionRequest {

    /**
     * The name of the schema to delete.
     * Must match the pattern for tenant schemas (tenant_xyz_schema format).
     */
    @NotNull(message = "Schema name is required")
    @NotBlank(message = "Schema name cannot be blank")
    @Pattern(regexp = "^[a-z0-9_]+$", message = "Schema name can only contain lowercase letters, numbers, and underscores")
    private String schemaName;

    /**
     * The service or user requesting the schema deletion.
     * Used for audit logging and authorization.
     */
    @NotNull(message = "Requester is required")
    @NotBlank(message = "Requester cannot be blank")
    private String requester;

    /**
     * Unique request identifier for idempotency.
     * Should be a UUID v4 string.
     */
    @NotNull(message = "Request ID is required")
    @NotBlank(message = "Request ID cannot be blank")
    private String requestId;

    /**
     * Whether to take a backup before deletion.
     * Recommended to be true for production environments.
     */
    @Builder.Default
    private boolean takeBackup = true;

    /**
     * Whether to force deletion even if there are active sessions.
     * Should be used with caution and typically requires operator approval.
     */
    @Builder.Default
    private boolean force = false;

    /**
     * Optional: location where backup will be stored.
     * Can be populated by the caller or determined by the service.
     */
    private String backupLocation;
}
