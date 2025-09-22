package com.lucid.automation.common.dto.messaging;

import lombok.*;

import java.time.Instant;

/**
 * DTO for Gmail-specific metadata in messaging context
 * Contains Gmail message headers and metadata for Kafka messaging
 *
 * @author vudu
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GmailMetadata {

    private String to;
    private String cc;
    private String bcc;
    private String gmailMessageId;
    private String threadId;
    private long historyId;
    private Instant internalDate;
    private String rfcMessageId;
    private String from;
    private String subject;
}