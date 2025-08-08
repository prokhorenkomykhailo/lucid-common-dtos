package com.lucid.common.logging;

import java.util.Map;
import java.util.UUID;

import static com.lucid.common.logging.CommonLoggingConstants.*;

/**
 * Utility class for managing trace context across all services.
 * Provides consistent trace ID and span ID generation and validation.
 */
public final class MdcUtils {
    
    private MdcUtils() {
        // Utility class, no instantiation
    }
    
    /**
     * Get or generate request ID from headers
     */
    public static String getOrGenerateRequestId(Map<String, String> headers) {
        String requestId = headers.get(REQUEST_ID_HEADER);
        if (requestId != null && !requestId.trim().isEmpty()) {
            return requestId;
        }
        
        // Check alternative header names
        String[] requestIdHeaders = {"X-Request-ID", "X-Correlation-ID", "X-Amzn-Trace-Id"};
        for (String header : requestIdHeaders) {
            String value = headers.get(header);
            if (value != null && !value.trim().isEmpty()) {
                return value;
            }
        }
        
        return UUID.randomUUID().toString();
    }
    
    /**
     * Generate a new trace ID (32 hex characters)
     */
    public static String generateTraceId() {
        // Generate two random UUIDs and combine them to get 32 hex chars
        String uuid1 = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        String uuid2 = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        return uuid1 + uuid2;
    }
    
    /**
     * Generate a new span ID (16 hex characters)
     */
    public static String generateSpanId() {
        // Generate random UUID and take first 16 hex characters
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }
    
    /**
     * Check if an ID is valid (not null, not empty, not all zeros)
     */
    public static boolean isValidId(String id) {
        return id != null && !id.trim().isEmpty() && !isAllZeros(id);
    }
    
    /**
     * Check if an ID is all zeros (invalid)
     */
    public static boolean isAllZeros(String id) {
        return id != null && id.matches("0+");
    }
    
    /**
     * Extract headers from a request into a Map for processing
     * This is a utility method to help services convert their request headers
     */
    public static String extractHeaderValue(Map<String, String> headers, String headerName) {
        return headers != null ? headers.get(headerName) : null;
    }
}
