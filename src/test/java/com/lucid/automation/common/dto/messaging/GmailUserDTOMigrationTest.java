package com.lucid.automation.common.dto.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit test for GmailUserDTO to verify uniqueUserId and avatarUrl migration.
 * Tests JSON serialization/deserialization for both new and legacy fields.
 *
 * @author vudu
 */
class GmailUserDTOMigrationTest {

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @Test
    void testSerializationIncludesBothNewAndLegacyFields() throws Exception {
        // Given - DTO with both new and legacy fields populated
        GmailUserDTO dto = GmailUserDTO.builder()
                .uniqueUserId("platform-user-123")
                .avatarUrl("https://example.com/avatar.png")
                .displayName("Test User Display")
                .gmailUserSub("google-sub-123")
                .pictureUrl("https://example.com/avatar.png")
                .email("test@example.com")
                .fullName("Test User")
                .givenName("Test")
                .familyName("User")
                .emailVerified(true)
                .locale("en-US")
                .hostedDomain("example.com")
                .createdAt(LocalDateTime.of(2023, 1, 1, 12, 0))
                .updatedAt(LocalDateTime.of(2023, 1, 2, 12, 0))
                .build();

        // When - serialize to JSON
        String json = objectMapper.writeValueAsString(dto);

        // Then - verify camelCase for new fields
        assertThat(json).contains("\"uniqueUserId\":\"platform-user-123\"");
        assertThat(json).contains("\"avatarUrl\":\"https://example.com/avatar.png\"");
        assertThat(json).contains("\"displayName\":\"Test User Display\"");

        // And - verify JSON property names for legacy fields
        assertThat(json).contains("\"gmailUserSub\":\"google-sub-123\"");
        assertThat(json).contains("\"picture_url\":\"https://example.com/avatar.png\"");

        // And - verify other JSON property mappings
        assertThat(json).contains("\"full_name\":\"Test User\"");
        assertThat(json).contains("\"given_name\":\"Test\"");
        assertThat(json).contains("\"family_name\":\"User\"");
        assertThat(json).contains("\"email_verified\":true");
        assertThat(json).contains("\"hosted_domain\":\"example.com\"");
    }

    @Test
    void testDeserializationHandlesBothNewAndLegacyFields() throws Exception {
        // Given - JSON with both new and legacy fields
        String json = """
                {
                    "uniqueUserId": "platform-user-456",
                    "avatarUrl": "https://example.com/new-avatar.jpg",
                    "displayName": "Jane Doe Display",
                    "gmailUserSub": "google-sub-456",
                    "picture_url": "https://example.com/legacy-picture.jpg",
                    "email": "user@example.com",
                    "full_name": "Jane Doe",
                    "given_name": "Jane",
                    "family_name": "Doe",
                    "email_verified": false,
                    "locale": "fr-FR",
                    "hosted_domain": "company.com"
                }
                """;

        // When - deserialize from JSON
        GmailUserDTO dto = objectMapper.readValue(json, GmailUserDTO.class);

        // Then - verify new fields are correctly mapped
        assertThat(dto.getUniqueUserId()).isEqualTo("platform-user-456");
        assertThat(dto.getAvatarUrl()).isEqualTo("https://example.com/new-avatar.jpg");
        assertThat(dto.getDisplayName()).isEqualTo("Jane Doe Display");

        // And - verify legacy fields are still mapped
        assertThat(dto.getGmailUserSub()).isEqualTo("google-sub-456");
        assertThat(dto.getPictureUrl()).isEqualTo("https://example.com/legacy-picture.jpg");

        // And - verify other fields
        assertThat(dto.getEmail()).isEqualTo("user@example.com");
        assertThat(dto.getFullName()).isEqualTo("Jane Doe");
        assertThat(dto.getGivenName()).isEqualTo("Jane");
        assertThat(dto.getFamilyName()).isEqualTo("Doe");
        assertThat(dto.getEmailVerified()).isFalse();
        assertThat(dto.getLocale()).isEqualTo("fr-FR");
        assertThat(dto.getHostedDomain()).isEqualTo("company.com");
    }

    @Test
    void testNullFieldsAreNotIncludedInJson() throws Exception {
        // Given - DTO with null values for optional fields
        GmailUserDTO dto = GmailUserDTO.builder()
                .email("minimal@example.com")
                .uniqueUserId("user-789")
                // avatarUrl, pictureUrl, etc. are null
                .build();

        // When - serialize to JSON
        String json = objectMapper.writeValueAsString(dto);

        // Then - verify null fields are excluded due to @JsonInclude(NON_NULL)
        assertThat(json).doesNotContain("avatarUrl");
        assertThat(json).doesNotContain("picture_url");
        assertThat(json).doesNotContain("gmailUserSub");
        assertThat(json).doesNotContain("fullName");

        // But - verify non-null fields are present
        assertThat(json).contains("\"email\":\"minimal@example.com\"");
        assertThat(json).contains("\"uniqueUserId\":\"user-789\"");
    }

    @Test
    void testBackwardCompatibilityWithLegacyJson() throws Exception {
        // Given - legacy JSON without new fields (backward compatibility test)
        String legacyJson = """
                {
                    "gmailUserSub": "google-sub-legacy",
                    "picture_url": "https://example.com/old.jpg",
                    "email": "legacy@example.com",
                    "full_name": "Legacy User"
                }
                """;

        // When - deserialize legacy JSON
        GmailUserDTO dto = objectMapper.readValue(legacyJson, GmailUserDTO.class);

        // Then - verify legacy fields are mapped
        assertThat(dto.getGmailUserSub()).isEqualTo("google-sub-legacy");
        assertThat(dto.getPictureUrl()).isEqualTo("https://example.com/old.jpg");
        assertThat(dto.getEmail()).isEqualTo("legacy@example.com");
        assertThat(dto.getFullName()).isEqualTo("Legacy User");

        // And - verify new fields are null (not breaking)
        assertThat(dto.getUniqueUserId()).isNull();
        assertThat(dto.getAvatarUrl()).isNull();
        assertThat(dto.getDisplayName()).isNull();
    }

    @Test
    void testForwardCompatibilityWithNewJsonOnly() throws Exception {
        // Given - JSON with only new fields (consumer preference scenario)
        String newJson = """
                {
                    "uniqueUserId": "platform-user-new",
                    "avatarUrl": "https://example.com/new-avatar.png",
                    "email": "new@example.com"
                }
                """;

        // When - deserialize new JSON
        GmailUserDTO dto = objectMapper.readValue(newJson, GmailUserDTO.class);

        // Then - verify new fields are mapped
        assertThat(dto.getUniqueUserId()).isEqualTo("platform-user-new");
        assertThat(dto.getAvatarUrl()).isEqualTo("https://example.com/new-avatar.png");
        assertThat(dto.getEmail()).isEqualTo("new@example.com");

        // And - verify legacy fields are null (graceful handling)
        assertThat(dto.getGmailUserSub()).isNull();
        assertThat(dto.getPictureUrl()).isNull();
        assertThat(dto.getDisplayName()).isNull();
    }

    @Test
    void testDisplayNameFieldHandling() throws Exception {
        // Given - DTO with displayName
        GmailUserDTO dto = GmailUserDTO.builder()
                .email("user@example.com")
                .displayName("Alice Smith")
                .fullName("Alice Jane Smith")
                .build();

        // When - serialize to JSON
        String json = objectMapper.writeValueAsString(dto);

        // Then - verify displayName is serialized in camelCase
        assertThat(json).contains("\"displayName\":\"Alice Smith\"");
        assertThat(json).contains("\"full_name\":\"Alice Jane Smith\"");

        // When - deserialize from JSON
        GmailUserDTO deserializedDto = objectMapper.readValue(json, GmailUserDTO.class);

        // Then - verify both fields are correctly mapped
        assertThat(deserializedDto.getDisplayName()).isEqualTo("Alice Smith");
        assertThat(deserializedDto.getFullName()).isEqualTo("Alice Jane Smith");
    }

    @Test
    void testDisplayNameBackwardCompatibility() throws Exception {
        // Given - JSON without displayName (older payload format)
        String legacyJsonWithoutDisplayName = """
                {
                    "uniqueUserId": "platform-user-legacy",
                    "email": "legacy@example.com",
                    "full_name": "Legacy Full Name",
                    "given_name": "Legacy",
                    "family_name": "Name"
                }
                """;

        // When - deserialize legacy JSON
        GmailUserDTO dto = objectMapper.readValue(legacyJsonWithoutDisplayName, GmailUserDTO.class);

        // Then - verify displayName is null and doesn't break deserialization
        assertThat(dto.getDisplayName()).isNull();
        assertThat(dto.getFullName()).isEqualTo("Legacy Full Name");
        assertThat(dto.getEmail()).isEqualTo("legacy@example.com");
    }
}