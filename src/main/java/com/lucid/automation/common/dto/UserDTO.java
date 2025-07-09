package com.lucid.automation.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO representing user information across Lucid services
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "User information")
public class UserDTO {
    
    @JsonProperty("id")
    @Schema(description = "User ID", example = "U12345")
    private String id;
    
    @JsonProperty("username")
    @Schema(description = "Username", example = "john.doe")
    private String username;
    
    @JsonProperty("displayName")
    @Schema(description = "Display name", example = "John Doe")
    private String displayName;
    
    @JsonProperty("imageUrl")
    @Schema(description = "User avatar image URL")
    private String imageUrl;
    
    /**
     * Create UserDTO from just a user ID/name (for backward compatibility)
     */
    public static UserDTO fromString(String userIdOrName) {
        if (userIdOrName == null || userIdOrName.trim().isEmpty()) {
            return new UserDTO(null, null, null, null);
        }
        
        String trimmed = userIdOrName.trim();
        return UserDTO.builder()
                .id(trimmed)
                .username(trimmed)
                .displayName(trimmed)
                .imageUrl(trimmed.length() > 0 ? 
                    "https://via.placeholder.com/40x40?text=" + trimmed.charAt(0) : 
                    "https://via.placeholder.com/40x40?text=U")
                .build();
    }
}
