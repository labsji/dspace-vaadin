package org.dspace.vaadin.converter;

import org.dspace.vaadin.dto.*;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Converts DSpace domain objects to Vaadin DTOs
 * Requirements: 1.5, 5.3
 */
@Component
public class DSpaceToVaadinConverter {

    public ItemDTO convertItem(Object dspaceItem) {
        if (dspaceItem == null) return null;
        
        ItemDTO dto = new ItemDTO();
        // Basic conversion - will be enhanced when DSpace objects are available
        dto.setUuid(extractField(dspaceItem, "uuid", String.class));
        dto.setHandle(extractField(dspaceItem, "handle", String.class));
        dto.setName(extractField(dspaceItem, "name", String.class));
        dto.setInArchive(extractField(dspaceItem, "inArchive", Boolean.class, true));
        dto.setDiscoverable(extractField(dspaceItem, "discoverable", Boolean.class, true));
        return dto;
    }

    public CommunityDTO convertCommunity(Object dspaceCommunity) {
        if (dspaceCommunity == null) return null;
        
        CommunityDTO dto = new CommunityDTO();
        dto.setUuid(extractField(dspaceCommunity, "uuid", String.class));
        dto.setHandle(extractField(dspaceCommunity, "handle", String.class));
        dto.setName(extractField(dspaceCommunity, "name", String.class));
        return dto;
    }

    public CollectionDTO convertCollection(Object dspaceCollection) {
        if (dspaceCollection == null) return null;
        
        CollectionDTO dto = new CollectionDTO();
        dto.setUuid(extractField(dspaceCollection, "uuid", String.class));
        dto.setHandle(extractField(dspaceCollection, "handle", String.class));
        dto.setName(extractField(dspaceCollection, "name", String.class));
        return dto;
    }

    public List<ItemDTO> convertItems(List<?> dspaceItems) {
        return dspaceItems.stream()
                .map(this::convertItem)
                .collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    private <T> T extractField(Object obj, String fieldName, Class<T> type) {
        return extractField(obj, fieldName, type, null);
    }

    @SuppressWarnings("unchecked")
    private <T> T extractField(Object obj, String fieldName, Class<T> type, T defaultValue) {
        try {
            var field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            Object value = field.get(obj);
            return value != null ? (T) value : defaultValue;
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
