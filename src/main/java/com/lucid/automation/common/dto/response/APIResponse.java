package com.lucid.automation.common.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Standardized API response wrapper for all Lucid services
 * @param <T> Type of data in the response
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class APIResponse<T> {
    
    private boolean success;
    private String message;
    private T data;
    private String error;
    
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;
    
    /**
     * Create a successful response with data
     * 
     * @param data The response data
     * @param <T> Type of the response data
     * @return A success response
     */
    public static <T> APIResponse<T> success(T data) {
        return APIResponse.<T>builder()
                .success(true)
                .message("Operation successful")
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }
    
    /**
     * Create a successful response with a message and data
     * 
     * @param message Success message
     * @param data The response data
     * @param <T> Type of the response data
     * @return A success response
     */
    public static <T> APIResponse<T> success(String message, T data) {
        return APIResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }
    
    /**
     * Create a successful response with only a message
     * 
     * @param message Success message
     * @param <T> Type of the response data
     * @return A success response
     */
    public static <T> APIResponse<T> success(String message) {
        return APIResponse.<T>builder()
                .success(true)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
    
    /**
     * Create an error response
     * 
     * @param error Error message
     * @param <T> Type of the response data
     * @return An error response
     */
    public static <T> APIResponse<T> error(String error) {
        return APIResponse.<T>builder()
                .success(false)
                .error(error)
                .message("Operation failed")
                .timestamp(LocalDateTime.now())
                .build();
    }
    
    /**
     * Create an error response with custom message
     * 
     * @param message Custom error message
     * @param error Detailed error description
     * @param <T> Type of the response data
     * @return An error response
     */
    public static <T> APIResponse<T> error(String message, String error) {
        return APIResponse.<T>builder()
                .success(false)
                .message(message)
                .error(error)
                .timestamp(LocalDateTime.now())
                .build();
    }
    
    /**
     * Add data to an existing response
     * 
     * @param data The data to add
     * @return The same response with data added
     */
    public APIResponse<T> withData(T data) {
        this.setData(data);
        return this;
    }
}
