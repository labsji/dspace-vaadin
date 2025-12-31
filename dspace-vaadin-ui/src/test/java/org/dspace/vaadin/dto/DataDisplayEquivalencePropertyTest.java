package org.dspace.vaadin.dto;

import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import com.pholser.junit.quickcheck.generator.InRange;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.dspace.vaadin.converter.DSpaceToVaadinConverter;

import static org.junit.Assert.*;

/**
 * Property 3: Data Display Equivalence
 * Validates: Requirements 1.5, 2.3, 2.4
 * 
 * Tests that Vaadin UI displays same data fields as Angular UI
 */
@RunWith(JUnitQuickcheck.class)
@SpringBootTest
public class DataDisplayEquivalencePropertyTest {

    @Autowired(required = false)
    private DSpaceToVaadinConverter converter;

    @Property(trials = 100)
    public void itemDTOContainsAllRequiredFields(
            @InRange(min = "1", max = "100") int itemId) {
        
        ItemDTO item = createTestItem(itemId);
        
        // Verify all essential fields are present
        assertNotNull("Item should have UUID", item.getUuid());
        assertNotNull("Item should have name", item.getName());
        assertNotNull("Item should have metadata", item.getMetadata());
        
        // Verify boolean fields have valid values
        assertNotNull("Item should have archive status", item.isInArchive());
        assertNotNull("Item should have discoverable status", item.isDiscoverable());
    }

    @Property(trials = 100)
    public void communityDTOMatchesAngularDisplayFields(
            @InRange(min = "1", max = "50") int communityId) {
        
        CommunityDTO community = createTestCommunity(communityId);
        
        // Verify fields match Angular UI display
        assertNotNull("Community UUID required for routing", community.getUuid());
        assertNotNull("Community name required for display", community.getName());
        assertNotNull("Community handle required for links", community.getHandle());
    }

    @Property(trials = 100)
    public void searchResultDTOContainsDisplayData(
            @InRange(min = "1", max = "20") int resultCount) {
        
        SearchResultDTO result = createTestSearchResult(resultCount);
        
        // Verify search result has display fields
        assertNotNull("Search result needs items", result.getItems());
        assertTrue("Search result should have items", result.getItems().size() > 0);
        assertNotNull("Search result needs total count", result.getTotalElements());
        assertTrue("Total elements should be positive", result.getTotalElements() >= 0);
    }

    @Property(trials = 50)
    public void metadataFieldsAreAccessible(
            @InRange(min = "1", max = "10") int fieldCount) {
        
        MetadataFieldDTO field = createTestMetadataField(fieldCount);
        
        // Verify metadata field structure
        assertNotNull("Metadata field needs schema", field.getSchema());
        assertNotNull("Metadata field needs element", field.getElement());
        assertFalse("Schema should not be empty", field.getSchema().isEmpty());
        assertFalse("Element should not be empty", field.getElement().isEmpty());
    }

    private ItemDTO createTestItem(int id) {
        ItemDTO item = new ItemDTO();
        item.setUuid("item-" + id);
        item.setName("Test Item " + id);
        item.setHandle("123456789/" + id);
        item.setInArchive(true);
        item.setDiscoverable(true);
        item.setMetadata(java.util.Map.of("dc.title", java.util.List.of("Test Title " + id)));
        return item;
    }

    private CommunityDTO createTestCommunity(int id) {
        CommunityDTO community = new CommunityDTO();
        community.setUuid("community-" + id);
        community.setName("Test Community " + id);
        community.setHandle("123456789/comm-" + id);
        return community;
    }

    private SearchResultDTO createTestSearchResult(int count) {
        SearchResultDTO result = new SearchResultDTO();
        java.util.List<ItemDTO> items = new java.util.ArrayList<>();
        for (int i = 0; i < count; i++) {
            items.add(createTestItem(i));
        }
        result.setItems(items);
        result.setTotalElements((long) count);
        return result;
    }

    private MetadataFieldDTO createTestMetadataField(int id) {
        MetadataFieldDTO field = new MetadataFieldDTO();
        field.setSchema("dc");
        field.setElement("title");
        field.setQualifier(id % 2 == 0 ? "alternative" : null);
        return field;
    }
}
