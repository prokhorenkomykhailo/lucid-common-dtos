package com.lucid.automation.common.dto.enrichment;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Custom serializer for LocalDateTime that outputs array format [2025, 7, 10, 13, 19, 29]
 * to match the format expected by the AI and maintain consistency
 */
public class LocalDateTimeArraySerializer extends JsonSerializer<LocalDateTime> {

    @Override
    public void serialize(LocalDateTime dateTime, JsonGenerator generator, SerializerProvider provider) throws IOException {
        if (dateTime == null) {
            generator.writeNull();
            return;
        }
        
        // Write as array: [year, month, day, hour, minute, second]
        generator.writeStartArray();
        generator.writeNumber(dateTime.getYear());
        generator.writeNumber(dateTime.getMonthValue());
        generator.writeNumber(dateTime.getDayOfMonth());
        generator.writeNumber(dateTime.getHour());
        generator.writeNumber(dateTime.getMinute());
        generator.writeNumber(dateTime.getSecond());
        generator.writeEndArray();
    }
}
