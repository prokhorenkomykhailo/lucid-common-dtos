package com.lucid.automation.common.dto.enrichment;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Custom deserializer for LocalDateTime that handles multiple formats:
 * - Array format with time: [2025, 7, 10, 13, 19, 29]
 * - Array format date only: [2025, 7, 10] (defaults to start of day)
 * - Standard ISO string format
 */
public class LocalDateTimeArrayDeserializer extends JsonDeserializer<LocalDateTime> {

    @Override
    public LocalDateTime deserialize(JsonParser parser, DeserializationContext context) throws IOException {
        JsonNode node = parser.getCodec().readTree(parser);
        
        if (node == null || node.isNull()) {
            return null;
        }
        
        if (node.isArray() && node.size() >= 3) {
            // Handle array format: [2025, 7, 10, 13, 19, 29] or [2025, 7, 10]
            try {
                int year = node.get(0).asInt();
                int month = node.get(1).asInt();
                int day = node.get(2).asInt();
                
                // Check if time components are provided
                if (node.size() >= 6) {
                    // Full date-time format: [2025, 7, 10, 13, 19, 29]
                    int hour = node.get(3).asInt();
                    int minute = node.get(4).asInt();
                    int second = node.get(5).asInt();
                    return LocalDateTime.of(year, month, day, hour, minute, second);
                } else {
                    // Date only format: [2025, 7, 10] - default to start of day
                    return LocalDateTime.of(year, month, day, 0, 0, 0);
                }
            } catch (Exception e) {
                return null;
            }
        } else if (node.isTextual()) {
            // Handle string format
            try {
                return LocalDateTime.parse(node.asText());
            } catch (Exception e) {
                return null;
            }
        }
        
        return null;
    }
}
