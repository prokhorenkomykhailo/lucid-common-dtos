package com.lucid.automation.common.dto.enrichment;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Custom deserializer for SummaryPerPerson to handle array format dates
 */
public class SummaryPerPersonDeserializer extends JsonDeserializer<SummaryPerPerson> {

    @Override
    public SummaryPerPerson deserialize(JsonParser parser, DeserializationContext context) 
            throws IOException, JsonProcessingException {
        
        JsonNode node = parser.getCodec().readTree(parser);
        
        // Extract basic fields
        String id = getTextValue(node, "id");
        String username = getTextValue(node, "username");
        String displayName = getTextValue(node, "displayName");
        String imageUrl = getTextValue(node, "imageUrl");
        String summary = getTextValue(node, "summary");
        Integer messageCount = getIntValue(node, "messageCount");
        
        // Handle date fields with array format support
        LocalDateTime firstMessageDate = parseDateTime(node, "firstMessageDate");
        LocalDateTime lastMessageDate = parseDateTime(node, "lastMessageDate");
        
        // Handle list fields
        List<String> keyContributions = parseStringList(node, "keyContributions");
        List<String> actionItems = parseStringList(node, "actionItems");
        List<SourceDTO> sources = parseSourceList(node, "sources");
        
        return new SummaryPerPerson(
            id, username, displayName, imageUrl, summary, messageCount,
            firstMessageDate, lastMessageDate, keyContributions, actionItems, sources
        );
    }
    
    private String getTextValue(JsonNode node, String fieldName) {
        JsonNode fieldNode = node.get(fieldName);
        return fieldNode != null && !fieldNode.isNull() ? fieldNode.asText() : null;
    }
    
    private Integer getIntValue(JsonNode node, String fieldName) {
        JsonNode fieldNode = node.get(fieldName);
        return fieldNode != null && !fieldNode.isNull() ? fieldNode.asInt() : null;
    }
    
    private LocalDateTime parseDateTime(JsonNode parentNode, String fieldName) {
        JsonNode dateNode = parentNode.get(fieldName);
        if (dateNode == null || dateNode.isNull()) {
            return null;
        }
        
        try {
            if (dateNode.isArray() && dateNode.size() >= 6) {
                // Handle array format: [2025, 7, 10, 13, 19, 29]
                int year = dateNode.get(0).asInt();
                int month = dateNode.get(1).asInt();
                int day = dateNode.get(2).asInt();
                int hour = dateNode.get(3).asInt();
                int minute = dateNode.get(4).asInt();
                int second = dateNode.get(5).asInt();
                
                LocalDateTime result = LocalDateTime.of(year, month, day, hour, minute, second);
                return result;
            } else if (dateNode.isTextual()) {
                // Handle string format
                return LocalDateTime.parse(dateNode.asText());
            }
        } catch (Exception e) {
            // Silently ignore parsing errors and return null
        }
        
        return null;
    }
    
    private List<String> parseStringList(JsonNode parentNode, String fieldName) {
        JsonNode listNode = parentNode.get(fieldName);
        List<String> result = new ArrayList<>();
        
        if (listNode != null && listNode.isArray()) {
            for (JsonNode item : listNode) {
                if (item.isTextual()) {
                    result.add(item.asText());
                }
            }
        }
        
        return result;
    }

    private List<SourceDTO> parseSourceList(JsonNode parentNode, String fieldName) {
        JsonNode listNode = parentNode.get(fieldName);
        List<SourceDTO> result = new ArrayList<>();
        
        if (listNode != null && listNode.isArray()) {
            for (JsonNode item : listNode) {
                if (item.isObject()) {
                    // Parse as SourceDTO object
                    String permaLink = item.has("permaLink") && !item.get("permaLink").isNull() 
                        ? item.get("permaLink").asText() : null;
                    String shortText = item.has("shortText") && !item.get("shortText").isNull() 
                        ? item.get("shortText").asText() : null;
                    String name = item.has("name") && !item.get("name").isNull() 
                        ? item.get("name").asText() : "unknown";
                    result.add(new SourceDTO(permaLink, shortText, name));
                } else if (item.isTextual()) {
                    // Handle backward compatibility - convert string to SourceDTO
                    String text = item.asText();
                    result.add(new SourceDTO("deemerge.ai", text, "legacy"));
                }
            }
        }
        
        return result;
    }
}
