package org.dspace.vaadin.converter;

import org.dspace.vaadin.dto.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for DSpaceToVaadinConverter
 * Validates conversion logic and edge case handling
 */
@SpringBootTest
public class DSpaceToVaadinConverterTest {

    private DSpaceToVaadinConverter converter;
    private MetadataFieldMapper metadataMapper;

    @BeforeEach
    void setUp() {
        converter = new DSpaceToVaadinConverter();
        metadataMapper = new MetadataFieldMapper();
    }

    @Test
    void testConvertItemWithNullInput() {
        ItemDTO result = converter.convertItem(null);
        assertNull(result);
    }

    @Test
    void testConvertCommunityWithNullInput() {
        CommunityDTO result = converter.convertCommunity(null);
        assertNull(result);
    }

    @Test
    void testConvertCollectionWithNullInput() {
        CollectionDTO result = converter.convertCollection(null);
        assertNull(result);
    }

    @Test
    void testConvertBitstreamWithNullInput() {
        BitstreamDTO result = converter.convertBitstream(null);
        assertNull(result);
    }

    @Test
    void testConvertUserWithNullInput() {
        UserDTO result = converter.convertUser(null);
        assertNull(result);
    }

    @Test
    void testMetadataFieldValidation() {
        // Valid metadata field
        MetadataFieldDTO validField = new MetadataFieldDTO("dc", "title", null, "Test Title");
        assertTrue(metadataMapper.isValidMetadataField(validField));

        // Invalid schema
        MetadataFieldDTO invalidSchema = new MetadataFieldDTO("", "title", null, "Test Title");
        assertFalse(metadataMapper.isValidMetadataField(invalidSchema));

        // Invalid element
        MetadataFieldDTO invalidElement = new MetadataFieldDTO("dc", "", null, "Test Title");
        assertFalse(metadataMapper.isValidMetadataField(invalidElement));

        // Null value
        MetadataFieldDTO nullValue = new MetadataFieldDTO("dc", "title", null, null);
        assertFalse(metadataMapper.isValidMetadataField(nullValue));
    }

    @Test
    void testSanitizeMetadataValue() {
        // Normal value
        assertEquals("Test Value", metadataMapper.sanitizeMetadataValue("Test Value"));

        // Null value
        assertEquals("", metadataMapper.sanitizeMetadataValue(null));

        // Empty value
        assertEquals("", metadataMapper.sanitizeMetadataValue(""));

        // Value with whitespace
        assertEquals("Test Value", metadataMapper.sanitizeMetadataValue("  Test Value  "));

        // Value with control characters
        String withControl = "Test\u0001Value\u0002";
        assertEquals("TestValue", metadataMapper.sanitizeMetadataValue(withControl));
    }

    @Test
    void testConvertMetadataToFields() {
        Map<String, List<String>> metadata = new HashMap<>();
        metadata.put("dc.title", Arrays.asList("Title 1", "Title 2"));
        metadata.put("dc.creator", Arrays.asList("Author 1"));
        metadata.put("dcterms.abstract", Arrays.asList("Abstract text"));

        List<MetadataFieldDTO> fields = metadataMapper.convertMetadataToFields(metadata);

        assertEquals(4, fields.size());

        // Check that all fields are valid
        for (MetadataFieldDTO field : fields) {
            assertTrue(metadataMapper.isValidMetadataField(field));
        }

        // Check specific field
        MetadataFieldDTO titleField = fields.stream()
            .filter(f -> "dc".equals(f.getSchema()) && "title".equals(f.getElement()))
            .findFirst()
            .orElse(null);
        
        assertNotNull(titleField);
        assertTrue(titleField.getValue().startsWith("Title"));
    }

    @Test
    void testConvertMetadataToFieldsWithNullInput() {
        List<MetadataFieldDTO> fields = metadataMapper.convertMetadataToFields(null);
        assertNotNull(fields);
        assertTrue(fields.isEmpty());
    }

    @Test
    void testConvertMetadataToFieldsWithEmptyMap() {
        Map<String, List<String>> metadata = new HashMap<>();
        List<MetadataFieldDTO> fields = metadataMapper.convertMetadataToFields(metadata);
        assertNotNull(fields);
        assertTrue(fields.isEmpty());
    }

    /**
     * Mock DSpace Item for testing
     */
    private static class MockDSpaceItem {
        private String id = "test-uuid";
        private String handle = "123456789/1";
        private String name = "Test Item";
        private boolean inArchive = true;
        private boolean discoverable = true;
        private boolean withdrawn = false;
        private Date lastModified = new Date();

        public String getId() { return id; }
        public String getHandle() { return handle; }
        public String getName() { return name; }
        public boolean getInArchive() { return inArchive; }
        public boolean getDiscoverable() { return discoverable; }
        public boolean getWithdrawn() { return withdrawn; }
        public Date getLastModified() { return lastModified; }
        public List<Object> getMetadata() { return new ArrayList<>(); }
    }

    @Test
    void testConvertMockItem() {
        MockDSpaceItem mockItem = new MockDSpaceItem();
        ItemDTO result = converter.convertItem(mockItem);

        assertNotNull(result);
        assertEquals("test-uuid", result.getUuid());
        assertEquals("123456789/1", result.getHandle());
        assertEquals("Test Item", result.getName());
        assertTrue(result.isInArchive());
        assertTrue(result.isDiscoverable());
        assertFalse(result.isWithdrawn());
        assertNotNull(result.getLastModified());
    }
}
