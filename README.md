# Lucid Common DTOs

This library contains shared Data Transfer Objects (DTOs) used across all Lucid microservices to ensure consistency and reduce code duplication.

## Overview

The Lucid Common DTOs library provides standardized data models for:

- **AI Operations** (`com.lucid.automation.common.dto.ai`)
- **Messaging** (`com.lucid.automation.common.dto.messaging`) 
- **API Responses** (`com.lucid.automation.common.dto.response`)
- **Data Enrichment** (`com.lucid.automation.common.dto.enrichment`)
- **Common Entities** (`com.lucid.automation.common.dto`)

## Key Features

- **Standardized API Responses**: Unified `APIResponse<T>` wrapper
- **AI Integration DTOs**: Common models for AI service communication
- **Message Models**: Shared message representation across services
- **Validation Support**: Built-in Jakarta validation annotations
- **OpenAPI Documentation**: Swagger annotations for automatic documentation
- **JSON Serialization**: Optimized Jackson configurations

## DTOs Included

### AI Operations
- `TextQueryRequestDTO` - Request payload for AI text processing
- `TextQueryResponseDTO` - Response from AI services

### API Responses
- `APIResponse<T>` - Standardized response wrapper with success/error handling

### Common Entities
- `UserDTO` - User information representation

### Messaging
- `MessageDTO` - Common message structure for chat/communication platforms

## Usage

### Adding as Dependency

Add to your service's `pom.xml`:

```xml
<dependency>
    <groupId>com.lucid.automation</groupId>
    <artifactId>lucid-common-dtos</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

### Example Usage

```java
// Using APIResponse
import com.lucid.automation.common.dto.response.APIResponse;

public ResponseEntity<APIResponse<String>> example() {
    return ResponseEntity.ok(APIResponse.success("Operation completed successfully", "result"));
}

// Using AI DTOs
import com.lucid.automation.common.dto.ai.TextQueryRequestDTO;
import com.lucid.automation.common.dto.ai.TextQueryResponseDTO;

@PostMapping("/query")
public ResponseEntity<APIResponse<TextQueryResponseDTO>> processQuery(
    @RequestBody TextQueryRequestDTO request) {
    // Process query...
    return ResponseEntity.ok(APIResponse.success(response));
}
```

## Building

```bash
cd lucid-common-dtos
mvn clean compile
mvn clean install
```

This will install the library to your local Maven repository for use by other services.

## Service Integration

To integrate this library into existing services:

1. **Add dependency** to service `pom.xml`
2. **Replace local DTOs** with common DTOs 
3. **Update imports** to use `com.lucid.automation.common.dto.*`
4. **Remove duplicate DTO classes** from service packages

## Versioning

This library follows semantic versioning:
- **Major** version: Breaking changes to existing DTOs
- **Minor** version: New DTOs or backward-compatible enhancements  
- **Patch** version: Bug fixes and documentation updates

## Contributing

When adding new DTOs:

1. Ensure they are truly common across multiple services
2. Add proper validation annotations
3. Include comprehensive Swagger documentation
4. Follow existing naming conventions
5. Add unit tests for complex DTOs
6. Update this README

## Dependencies

- **Spring Boot** 3.4.5
- **Jackson** for JSON serialization
- **Lombok** for reducing boilerplate
- **Jakarta Validation** for input validation
- **Swagger Core** for API documentation
