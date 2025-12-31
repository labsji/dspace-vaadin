package org.dspace.vaadin.converter;

import org.dspace.vaadin.dto.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Converter component for transforming DSpace domain objects to Vaadin DTOs
 * Validates: Requirements 1.5, 5.3
 */
@Component
public class DSpaceToVaadinConverter {

    /**
     * Convert DSpace Item to ItemDTO
     */
    public ItemDTO convertItem(Object dspaceItem) {
        if (dspaceItem == null) return null;
        
        ItemDTO dto = new ItemDTO();
        
        // Use reflection to extract data from DSpace Item
        try {
            dto.setUuid(getFieldValue(dspaceItem, "id", String.class));
            dto.setHandle(getFieldValue(dspaceItem, "handle", String.class));
            dto.setName(getFieldValue(dspaceItem, "name", String.class));
            dto.setInArchive(getFieldValue(dspaceItem, "inArchive", Boolean.class, false));
            dto.setDiscoverable(getFieldValue(dspaceItem, "discoverable", Boolean.class, true));
            dto.setWithdrawn(getFieldValue(dspaceItem, "withdrawn", Boolean.class, false));
            
            // Convert metadata
            Object metadata = getFieldValue(dspaceItem, "metadata");
            if (metadata != null) {
                dto.setMetadata(convertMetadata(metadata));
            }
            
            // Convert last modified date
            Date lastMod = getFieldValue(dspaceItem, "lastModified", Date.class);
            if (lastMod != null) {
                dto.setLastModified(LocalDateTime.ofInstant(lastMod.toInstant(), ZoneId.systemDefault()));
            }
            
        } catch (Exception e) {
            // Handle conversion errors gracefully
            System.err.println("Error converting DSpace Item: " + e.getMessage());
        }
        
        return dto;
    }

    /**
     * Convert DSpace Community to CommunityDTO
     */
    public CommunityDTO convertCommunity(Object dspaceCommunity) {
        if (dspaceCommunity == null) return null;
        
        CommunityDTO dto = new CommunityDTO();
        
        try {
            dto.setUuid(getFieldValue(dspaceCommunity, "id", String.class));
            dto.setHandle(getFieldValue(dspaceCommunity, "handle", String.class));
            dto.setName(getFieldValue(dspaceCommunity, "name", String.class));
            
            // Convert metadata
            Object metadata = getFieldValue(dspaceCommunity, "metadata");
            if (metadata != null) {
                dto.setMetadata(convertMetadata(metadata));
                
                // Extract specific fields from metadata
                Map<String, List<String>> metaMap = dto.getMetadata();
                dto.setShortDescription(getFirstMetadataValue(metaMap, "dc.description.abstract"));
                dto.setIntroductoryText(getFirstMetadataValue(metaMap, "dc.description"));
                dto.setCopyrightText(getFirstMetadataValue(metaMap, "dc.rights"));
            }
            
        } catch (Exception e) {
            System.err.println("Error converting DSpace Community: " + e.getMessage());
        }
        
        return dto;
    }

    /**
     * Convert DSpace Collection to CollectionDTO
     */
    public CollectionDTO convertCollection(Object dspaceCollection) {
        if (dspaceCollection == null) return null;
        
        CollectionDTO dto = new CollectionDTO();
        
        try {
            dto.setUuid(getFieldValue(dspaceCollection, "id", String.class));
            dto.setHandle(getFieldValue(dspaceCollection, "handle", String.class));
            dto.setName(getFieldValue(dspaceCollection, "name", String.class));
            
            // Convert metadata
            Object metadata = getFieldValue(dspaceCollection, "metadata");
            if (metadata != null) {
                dto.setMetadata(convertMetadata(metadata));
                
                // Extract specific fields from metadata
                Map<String, List<String>> metaMap = dto.getMetadata();
                dto.setShortDescription(getFirstMetadataValue(metaMap, "dc.description.abstract"));
                dto.setIntroductoryText(getFirstMetadataValue(metaMap, "dc.description"));
                dto.setCopyrightText(getFirstMetadataValue(metaMap, "dc.rights"));
                dto.setLicense(getFirstMetadataValue(metaMap, "dc.rights.license"));
            }
            
        } catch (Exception e) {
            System.err.println("Error converting DSpace Collection: " + e.getMessage());
        }
        
        return dto;
    }

    /**
     * Convert DSpace Bitstream to BitstreamDTO
     */
    public BitstreamDTO convertBitstream(Object dspaceBitstream) {
        if (dspaceBitstream == null) return null;
        
        BitstreamDTO dto = new BitstreamDTO();
        
        try {
            dto.setUuid(getFieldValue(dspaceBitstream, "id", String.class));
            dto.setName(getFieldValue(dspaceBitstream, "name", String.class));
            dto.setDescription(getFieldValue(dspaceBitstream, "description", String.class));
            dto.setSizeBytes(getFieldValue(dspaceBitstream, "sizeBytes", Long.class));
            dto.setChecksum(getFieldValue(dspaceBitstream, "checksum", String.class));
            dto.setChecksumAlgorithm(getFieldValue(dspaceBitstream, "checksumAlgorithm", String.class));
            dto.setSequenceId(getFieldValue(dspaceBitstream, "sequenceID", Integer.class));
            
            // Get format information
            Object format = getFieldValue(dspaceBitstream, "format");
            if (format != null) {
                dto.setMimeType(getFieldValue(format, "mimetype", String.class));
                dto.setFormat(getFieldValue(format, "shortDescription", String.class));
            }
            
        } catch (Exception e) {
            System.err.println("Error converting DSpace Bitstream: " + e.getMessage());
        }
        
        return dto;
    }

    /**
     * Convert DSpace EPerson to UserDTO
     */
    public UserDTO convertUser(Object dspaceEPerson) {
        if (dspaceEPerson == null) return null;
        
        UserDTO dto = new UserDTO();
        
        try {
            dto.setUuid(getFieldValue(dspaceEPerson, "id", String.class));
            dto.setEmail(getFieldValue(dspaceEPerson, "email", String.class));
            dto.setFirstName(getFieldValue(dspaceEPerson, "firstName", String.class));
            dto.setLastName(getFieldValue(dspaceEPerson, "lastName", String.class));
            dto.setFullName(getFieldValue(dspaceEPerson, "fullName", String.class));
            dto.setActive(getFieldValue(dspaceEPerson, "canLogIn", Boolean.class, true));
            dto.setRequireCertificate(getFieldValue(dspaceEPerson, "requireCertificate", Boolean.class, false));
            dto.setSelfRegistered(getFieldValue(dspaceEPerson, "selfRegistered", Boolean.class, false));
            dto.setLanguage(getFieldValue(dspaceEPerson, "language", String.class));
            
            // Convert last active date
            Date lastActive = getFieldValue(dspaceEPerson, "lastActive", Date.class);
            if (lastActive != null) {
                dto.setLastActive(LocalDateTime.ofInstant(lastActive.toInstant(), ZoneId.systemDefault()));
            }
            
        } catch (Exception e) {
            System.err.println("Error converting DSpace EPerson: " + e.getMessage());
        }
        
        return dto;
    }

    /**
     * Convert DSpace metadata to Map format
     */
    private Map<String, List<String>> convertMetadata(Object metadata) {
        Map<String, List<String>> result = new HashMap<>();
        
        try {
            if (metadata instanceof Collection) {
                Collection<?> metadataList = (Collection<?>) metadata;
                
                for (Object metadataValue : metadataList) {
                    String schema = getFieldValue(metadataValue, "schema", String.class);
                    String element = getFieldValue(metadataValue, "element", String.class);
                    String qualifier = getFieldValue(metadataValue, "qualifier", String.class);
                    String value = getFieldValue(metadataValue, "value", String.class);
                    
                    if (schema != null && element != null && value != null) {
                        String key = schema + "." + element;
                        if (qualifier != null && !qualifier.isEmpty()) {
                            key += "." + qualifier;
                        }
                        
                        result.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error converting metadata: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * Get first metadata value for a given key
     */
    private String getFirstMetadataValue(Map<String, List<String>> metadata, String key) {
        List<String> values = metadata.get(key);
        return (values != null && !values.isEmpty()) ? values.get(0) : null;
    }

    /**
     * Generic method to get field value using reflection
     */
    @SuppressWarnings("unchecked")
    private <T> T getFieldValue(Object obj, String fieldName, Class<T> type) {
        return getFieldValue(obj, fieldName, type, null);
    }

    /**
     * Generic method to get field value using reflection with default
     */
    @SuppressWarnings("unchecked")
    private <T> T getFieldValue(Object obj, String fieldName, Class<T> type, T defaultValue) {
        if (obj == null) return defaultValue;
        
        try {
            // Try getter method first
            String getterName = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
            java.lang.reflect.Method getter = obj.getClass().getMethod(getterName);
            Object value = getter.invoke(obj);
            
            if (value != null && type.isAssignableFrom(value.getClass())) {
                return (T) value;
            }
            
            // Convert common types
            if (value != null) {
                if (type == String.class) {
                    return (T) value.toString();
                } else if (type == Boolean.class && value instanceof Boolean) {
                    return (T) value;
                } else if (type == Integer.class && value instanceof Number) {
                    return (T) Integer.valueOf(((Number) value).intValue());
                } else if (type == Long.class && value instanceof Number) {
                    return (T) Long.valueOf(((Number) value).longValue());
                }
            }
            
        } catch (Exception e) {
            // Silently handle reflection errors
        }
        
        return defaultValue;
    }

    /**
     * Generic method to get field value without type checking
     */
    private Object getFieldValue(Object obj, String fieldName) {
        return getFieldValue(obj, fieldName, Object.class, null);
    }
}
