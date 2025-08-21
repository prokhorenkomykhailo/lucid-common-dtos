package com.lucid.automation.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for schema deletion operations.
 * Used for responses from schema deletion requests between services.
 * Provides structured response with error codes and audit information.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SchemaDeletionResponse {

    /**
     * Indicates whether the operation was successful or accepted for processing
     */
    private boolean success;

    /**
     * HTTP-like status for more detailed response handling
     */
    private String status;

    /**
     * A descriptive message about the operation result
     */
    private String message;

    /**
     * The unique request ID for tracking and idempotency
     */
    private String requestId;

    /**
     * Optional error code for structured error handling
     */
    private String errorCode;

    /**
     * The actual response data containing schema deletion details
     */
    private SchemaDeletionData data;

    /**
     * Timestamp when the response was generated
     */
    private LocalDateTime timestamp;

    /**
     * Nested class to represent schema deletion data
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class SchemaDeletionData {
        /**
         * The name of the schema that was deleted
         */
        private String schemaName;

        /**
         * The requester who initiated the deletion
         */
        private String requester;

        /**
         * Location of the backup if one was taken
         */
        private String backupLocation;

        /**
         * Timestamp when the schema was deleted
         */
        private LocalDateTime deletedAt;
    }

    /**
     * Factory method for successful synchronous deletion
     */
    public static SchemaDeletionResponse success(String requestId, SchemaDeletionData data) {
        return SchemaDeletionResponse.builder()
                .success(true)
                .status("success")
                .message("Schema deleted successfully")
                .requestId(requestId)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Factory method for accepted asynchronous deletion
     */
    public static SchemaDeletionResponse accepted(String requestId) {
        return SchemaDeletionResponse.builder()
                .success(true)
                .status("accepted")
                .message("Schema deletion scheduled successfully")
                .requestId(requestId)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Factory method for error response with error code
     */
    public static SchemaDeletionResponse error(String requestId, String message, String errorCode) {
        return SchemaDeletionResponse.builder()
                .success(false)
                .status("error")
                .message(message)
                .requestId(requestId)
                .errorCode(errorCode)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Factory method for conflict response (active sessions, locks)
     */
    public static SchemaDeletionResponse conflict(String requestId, String message, String errorCode) {
        return SchemaDeletionResponse.builder()
                .success(false)
                .status("conflict")
                .message(message)
                .requestId(requestId)
                .errorCode(errorCode)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Checks if the response indicates a successful operation (either sync or async)
     */
    public boolean isSuccessful() {
        return success && ("success".equals(status) || "accepted".equals(status));
    }

    /**
     * Checks if the response indicates a conflict (active sessions, locks, etc.)
     */
    public boolean isConflict() {
        return "conflict".equals(status);
    }

    /**
     * Checks if the response indicates an error
     */
    public boolean isError() {
        return "error".equals(status);
    }
}
