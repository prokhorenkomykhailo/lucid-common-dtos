# Migration Guide: Using Lucid Common DTOs

This guide explains how to migrate from service-specific DTOs to the shared Lucid Common DTOs library.

## 1. Add Dependency

### For Maven projects:

Add to your service's `pom.xml`:

```xml
<dependency>
    <groupId>com.lucid.automation</groupId>
    <artifactId>lucid-common-dtos</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

## 2. Update Import Statements

### Before:
```java
import com.lucid.automation.datastorage.dto.APIResponse;
import com.lucid.automation.datastorage.dto.ai.TextQueryRequestDTO;
import com.lucid.automation.datastorage.dto.ai.TextQueryResponseDTO;
import com.lucid.automation.datastorage.dto.UserDTO;
```

### After:
```java
import com.lucid.automation.common.dto.response.APIResponse;
import com.lucid.automation.common.dto.ai.TextQueryRequestDTO;
import com.lucid.automation.common.dto.ai.TextQueryResponseDTO;
import com.lucid.automation.common.dto.UserDTO;
```

## 3. Remove Duplicate DTOs

After updating imports, you can safely remove the following DTOs from your service packages:

### Data Storage Service (`lucid-data-storage-service`)
- `src/main/java/com/lucid/automation/datastorage/dto/ai/TextQueryRequestDTO.java`
- `src/main/java/com/lucid/automation/datastorage/dto/ai/TextQueryResponseDTO.java`
- `src/main/java/com/lucid/automation/datastorage/dto/APIResponse.java` (optional - you can keep service-specific extensions)
- `src/main/java/com/lucid/automation/datastorage/dto/UserDTO.java`

### AI Routing Service (`lucid-ai-routing-service`)
- `src/main/java/com/lucid/automation/airouting/dto/TextQueryRequestDTO.java`
- `src/main/java/com/lucid/automation/airouting/dto/TextQueryResponseDTO.java`
- `src/main/java/com/lucid/automation/airouting/dto/APIResponse.java` (optional)
- `src/main/java/com/lucid/automation/airouting/dto/UserDTO.java`

## 4. Update Service Code

### Example: Feign Client Updates

#### Before:
```java
@FeignClient(name = "lucid-ai-routing-service")
public interface AIRoutingServiceClient {
    @PostMapping("/api/internal/ai/text-query")
    ResponseEntity<com.lucid.automation.datastorage.dto.APIResponse<
        com.lucid.automation.datastorage.dto.ai.TextQueryResponseDTO>> 
    processTextQuery(@RequestBody com.lucid.automation.datastorage.dto.ai.TextQueryRequestDTO request);
}
```

#### After:
```java
@FeignClient(name = "lucid-ai-routing-service")
public interface AIRoutingServiceClient {
    @PostMapping("/api/internal/ai/text-query")
    ResponseEntity<APIResponse<TextQueryResponseDTO>> 
    processTextQuery(@RequestBody TextQueryRequestDTO request);
}
```

### Example: Controller Updates

#### Before:
```java
@PostMapping("/query")
public ResponseEntity<com.lucid.automation.airouting.dto.APIResponse<
    com.lucid.automation.airouting.dto.TextQueryResponseDTO>> 
processTextQuery(@RequestBody com.lucid.automation.airouting.dto.TextQueryRequestDTO request) {
    // implementation
}
```

#### After:
```java
@PostMapping("/query")
public ResponseEntity<APIResponse<TextQueryResponseDTO>> 
processTextQuery(@RequestBody TextQueryRequestDTO request) {
    // implementation
}
```

## 5. Build and Test

After making changes:

1. **Clean and rebuild** your services:
   ```bash
   mvn clean compile
   ```

2. **Run tests** to ensure everything works:
   ```bash
   mvn test
   ```

3. **Check for any remaining compilation errors** and update imports as needed.

## 6. Benefits After Migration

✅ **Consistency**: All services use the same DTO structure  
✅ **Reduced Duplication**: No more copying DTOs between services  
✅ **Centralized Updates**: Changes to DTOs are made in one place  
✅ **Type Safety**: Compile-time checking ensures compatibility  
✅ **Documentation**: Shared Swagger annotations across services  

## 7. Example Service Integration

Here's a complete example of how the `lucid-data-storage-service` now uses common DTOs:

```java
@Service
@RequiredArgsConstructor
public class AIRoutingService {
    
    private final AIRoutingServiceClient aiRoutingServiceClient;
    
    public TextQueryResponseDTO processTextQuery(String query) {
        TextQueryRequestDTO request = TextQueryRequestDTO.builder()
                .query(query)
                .build();
                
        ResponseEntity<APIResponse<TextQueryResponseDTO>> response = 
                aiRoutingServiceClient.processTextQuery(request);
                
        if (response.getBody() != null && response.getBody().isSuccess()) {
            return response.getBody().getData();
        }
        
        throw new RuntimeException("AI processing failed");
    }
}
```

## 8. Troubleshooting

### Common Issues:

1. **Import errors**: Make sure the common DTOs library is in your local Maven repository
2. **Compilation errors**: Update all imports to use the common package
3. **Missing methods**: Check if the common DTO has all methods your service needs
4. **Version conflicts**: Ensure all services use the same version of common DTOs

### Commands to help:

```bash
# Install common DTOs to local repository
cd lucid-common-dtos && mvn clean install

# Clean and rebuild service
cd your-service && mvn clean compile

# Find remaining old imports
grep -r "com.lucid.automation.datastorage.dto" src/
grep -r "com.lucid.automation.airouting.dto" src/
```
