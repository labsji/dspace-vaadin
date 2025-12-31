package org.dspace.vaadin.dto;

/**
 * Data Transfer Object for DSpace Metadata Fields in Vaadin UI
 */
public class MetadataFieldDTO {
    
    private String element;
    private String qualifier;
    private String schema;
    private String value;
    private String language;
    private String authority;
    private Integer confidence;
    private Integer place;
    
    // Constructors
    public MetadataFieldDTO() {}
    
    public MetadataFieldDTO(String schema, String element, String qualifier, String value) {
        this.schema = schema;
        this.element = element;
        this.qualifier = qualifier;
        this.value = value;
    }
    
    // Getters and Setters
    public String getElement() { return element; }
    public void setElement(String element) { this.element = element; }
    
    public String getQualifier() { return qualifier; }
    public void setQualifier(String qualifier) { this.qualifier = qualifier; }
    
    public String getSchema() { return schema; }
    public void setSchema(String schema) { this.schema = schema; }
    
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    
    public String getAuthority() { return authority; }
    public void setAuthority(String authority) { this.authority = authority; }
    
    public Integer getConfidence() { return confidence; }
    public void setConfidence(Integer confidence) { this.confidence = confidence; }
    
    public Integer getPlace() { return place; }
    public void setPlace(Integer place) { this.place = place; }
    
    /**
     * Get the full metadata field name (schema.element.qualifier)
     */
    public String getFullName() {
        StringBuilder fullName = new StringBuilder(schema).append(".").append(element);
        if (qualifier != null && !qualifier.isEmpty()) {
            fullName.append(".").append(qualifier);
        }
        return fullName.toString();
    }
}
