package com.lucid.automation.common.dto.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for message status updates sent back to data storage service
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageStatusUpdateDTO {

    private String correlationId;
    private MessageStatus status;
    private DeliveryStatus deliveryStatus;
    private String externalMessageId;
    private String externalThreadId;
    private String errorMessage;
    private String errorCode;
    private LocalDateTime timestamp;

    public enum MessageStatus {
        QUEUED,
        PROCESSING,
        SENT,
        FAILED,
        CANCELLED
    }

    public enum DeliveryStatus {
        PUBLISHED_TO_KAFKA,
        CONSUMED_FROM_KAFKA,
        SENT_TO_PLATFORM,
        DELIVERED,
        FAILED
    }
}
