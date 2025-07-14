package com.lucid.automation.common.dto.enrichment;

public enum UrgencyLevel {
    LOW(1), MEDIUM(2), HIGH(3), CRITICAL(4);
    
    private final int priority;
    UrgencyLevel(int priority) { this.priority = priority; }
    public int getPriority() { return priority; }
}
