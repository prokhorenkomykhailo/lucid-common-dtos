package com.lucid.common.logging;

/**
 * Common logging constants shared across all services
 */
public final class CommonLoggingConstants {
    
    private CommonLoggingConstants() {
        // Utility class, no instantiation
    }
    
    /**
     * Key used to store MDC context in Reactor Context
     */
    public static final String MDC_CONTEXT_KEY = "mdc";
    
    /**
     * Request ID key in MDC
     */
    public static final String REQUEST_ID = "requestId";
    
    /**
     * User ID key in MDC
     */
    public static final String USER_ID = "userId";
    
    /**
     * Service name key in MDC
     */
    public static final String SERVICE = "service";
    
    /**
     * Client IP key in MDC
     */
    public static final String CLIENT_IP = "clientIp";
    
    /**
     * Request path key in MDC
     */
    public static final String REQUEST_PATH = "path";
    
    /**
     * Request method key in MDC
     */
    public static final String REQUEST_METHOD = "method";
    
    /**
     * Trace ID key in MDC
     */
    public static final String TRACE_ID = "traceId";
    
    /**
     * Span ID key in MDC
     */
    public static final String SPAN_ID = "spanId";
    
    /**
     * Tenant ID key in MDC
     */
    public static final String TENANT_ID = "tenantId";
    
    // Header names for trace context propagation
    public static final String TRACE_ID_HEADER = "X-Trace-Id";
    public static final String SPAN_ID_HEADER = "X-Span-Id";
    public static final String REQUEST_ID_HEADER = "X-Request-Id";
    public static final String USER_ID_HEADER = "X-Auth-User";
    public static final String TENANT_ID_HEADER = "X-Tenant-Id";
}
