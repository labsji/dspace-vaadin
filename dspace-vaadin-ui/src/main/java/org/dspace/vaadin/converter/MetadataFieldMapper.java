package org.dspace.vaadin.converter;

import org.dspace.vaadin.dto.MetadataFieldDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Utility component for metadata field mapping and validation
 * Part of Task 2.1 - DSpace to Vaadin data conversion
 */
@Component
public class MetadataFieldMapper {

    /**
     * Convert metadata map to list of MetadataFieldDTO objects
     */
    public List<MetadataFieldDTO> convertMetadataToFields(Map<String, List<String>> metadata) {
        List<MetadataFieldDTO> fields = new ArrayList<>();
        
        if (metadata == null) return fields;
        
        for (Map.Entry<String, List<String>> entry : metadata.entrySet()) {
            String fullName = entry.getKey();
            List<String> values = entry.getValue();
            
            // Parse schema.element.qualifier format
            String[] parts = fullName.split("\\.");
            if (parts.length >= 2) {
                String schema = parts[0];
                String element = parts[1];
                String qualifier = parts.length > 2 ? parts[2] : null;
                
                // Create field for each value
                for (int i = 0; i < values.size(); i++) {
                    MetadataFieldDTO field = new MetadataFieldDTO(schema, element, qualifier, values.get(i));
                    field.setPlace(i);
                    fields.add(field);
                }
            }
        }
        
        return fields;
    }

    /**
     * Validate metadata field according to DSpace schema rules
     */
    public boolean isValidMetadataField(MetadataFieldDTO field) {
        if (field == null) return false;
        
        // Basic validation rules
        if (field.getSchema() == null || field.getSchema().trim().isEmpty()) return false;
        if (field.getElement() == null || field.getElement().trim().isEmpty()) return false;
        if (field.getValue() == null) return false;
        
        // Schema validation (common DSpace schemas)
        String schema = field.getSchema().toLowerCase();
        if (!isValidSchema(schema)) return false;
        
        // Element validation (no special characters)
        String element = field.getElement();
        if (!element.matches("^[a-zA-Z][a-zA-Z0-9_]*$")) return false;
        
        // Qualifier validation (optional, but if present must be valid)
        String qualifier = field.getQualifier();
        if (qualifier != null && !qualifier.isEmpty()) {
            if (!qualifier.matches("^[a-zA-Z][a-zA-Z0-9_]*$")) return false;
        }
        
        return true;
    }

    /**
     * Check if schema is a valid DSpace metadata schema
     */
    private boolean isValidSchema(String schema) {
        // Common DSpace metadata schemas
        String[] validSchemas = {
            "dc", "dcterms", "eperson", "dspace", "local", 
            "mods", "dim", "ore", "rdf", "foaf", "bibo"
        };
        
        for (String validSchema : validSchemas) {
            if (validSchema.equals(schema)) return true;
        }
        
        return false;
    }

    /**
     * Handle null values and edge cases in metadata conversion
     */
    public String sanitizeMetadataValue(String value) {
        if (value == null) return "";
        
        // Trim whitespace
        value = value.trim();
        
        // Handle empty strings
        if (value.isEmpty()) return "";
        
        // Remove control characters but preserve line breaks
        value = value.replaceAll("[\\p{Cntrl}&&[^\r\n\t]]", "");
        
        // Limit length to prevent memory issues
        if (value.length() > 32000) {
            value = value.substring(0, 32000) + "...";
        }
        
        return value;
    }

    /**
     * Extract authority and confidence values from DSpace metadata
     */
    public void setAuthorityInfo(MetadataFieldDTO field, Object dspaceMetadataValue) {
        if (field == null || dspaceMetadataValue == null) return;
        
        try {
            // Use reflection to get authority and confidence
            java.lang.reflect.Method getAuthority = dspaceMetadataValue.getClass().getMethod("getAuthority");
            java.lang.reflect.Method getConfidence = dspaceMetadataValue.getClass().getMethod("getConfidence");
            
            String authority = (String) getAuthority.invoke(dspaceMetadataValue);
            Integer confidence = (Integer) getConfidence.invoke(dspaceMetadataValue);
            
            field.setAuthority(authority);
            field.setConfidence(confidence);
            
        } catch (Exception e) {
            // Silently handle cases where authority/confidence methods don't exist
        }
    }
}
