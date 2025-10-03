# Lucid Common DTOs Documentation

This directory contains documentation for the shared Data Transfer Objects (DTOs) used across all Lucid services.

## 📚 Documentation

### Migration Guides
- **[USERDELETION_DTO_MIGRATION_SUMMARY.md](./USERDELETION_DTO_MIGRATION_SUMMARY.md)** - User deletion DTO standardization and migration

## 📦 Package Overview

The `lucid-common-dtos` module provides shared DTOs for:

### Messaging DTOs
- **IngestionEventDTO** - Wrapper for ingestion events from Slack/Gmail
- **IngestionMessageDTO** - Unified message DTO (v1.4.0) for all platforms
- **IngestionUserDTO** - Base user DTO with platform-specific extensions
  - **SlackUserDTO** - Slack-specific user fields
  - **GmailUserDTO** - Gmail-specific user fields (if added)

### Metadata DTOs
- **MetadataDTO** - Channel/workspace metadata
- **AttachmentDTO** - File attachments
- **ReactionDTO** - Message reactions

### API Response DTOs
- **APIResponse<T>** - Standardized API response wrapper

## 🔄 Version History

### v1.4.0 (October 2025) - **BREAKING CHANGE**
- **Added**: IngestionMessageDTO (unified for all platforms)
- **Deleted**: MessageDTO (Slack-specific)
- **Deleted**: GmailMessage (Gmail-specific)
- **Modified**: IngestionEventDTO.message (Object → IngestionMessageDTO)
- **Feature**: workspaceId field for cross-platform user identification

### v1.3.0 (September 2025)
- Added IngestionUserDTO and platform-specific extensions
- Standardized user DTO structure

### Earlier Versions
- See git history for detailed changes

## 🏗️ Architecture Principles

### 1. Platform Unification
All DTOs should support multiple platforms (Slack, Gmail, etc.) without requiring platform-specific casting or type checking.

### 2. Backward Compatibility
When possible, maintain backward compatibility. Use `@Deprecated` annotations for fields being phased out.

### 3. Immutability
Use Lombok `@Builder` pattern with `@JsonProperty` for immutable DTOs.

### 4. Documentation
All DTOs must have:
- JavaDoc comments
- `@Schema` annotations for OpenAPI
- Field-level documentation with examples

## 📝 Usage Guidelines

### Adding New DTOs

1. **Create in appropriate package**:
   - `messaging` - Message-related DTOs
   - `user` - User-related DTOs
   - `metadata` - Supporting metadata

2. **Use standard annotations**:
   ```java
   @Data
   @Builder
   @NoArgsConstructor
   @AllArgsConstructor
   @Schema(description = "...")
   public class MyDTO {
       @JsonProperty("fieldName")
       @Schema(description = "...", example = "...")
       private String fieldName;
   }
   ```

3. **Add helper methods** for common operations:
   ```java
   public String getBestWorkspaceId() {
       return workspaceId != null ? workspaceId : "default";
   }
   ```

### Breaking Changes

When making breaking changes:
1. Increment MINOR version (x.Y.0)
2. Document in this README
3. Update all dependent services
4. Create migration guide if needed

## 🔗 Dependent Services

All services depend on this module:
- lucid-gmail-ingestion-service
- lucid-slack-ingestion-service
- lucid-ai-routing-service
- lucid-data-storage-service
- lucid-auth-service

**After changes**: Run `mvn clean install` to update local Maven repo, then rebuild dependent services.

## 🧪 Testing

Run tests:
```bash
mvn clean test
```

Build and install locally:
```bash
mvn clean install
```

## 📞 Support

For questions about DTOs:
1. Check JavaDoc in source code
2. Review related service integration guides
3. Consult architecture documentation
