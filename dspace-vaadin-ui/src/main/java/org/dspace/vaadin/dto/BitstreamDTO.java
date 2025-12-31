package org.dspace.vaadin.dto;

/**
 * Data Transfer Object for DSpace Bitstreams in Vaadin UI
 */
public class BitstreamDTO {
    
    private String uuid;
    private String name;
    private String description;
    private String mimeType;
    private Long sizeBytes;
    private String checksum;
    private String checksumAlgorithm;
    private String format;
    private String retrieveLink;
    private boolean primary;
    private Integer sequenceId;
    
    // Constructors
    public BitstreamDTO() {}
    
    public BitstreamDTO(String uuid, String name, String mimeType) {
        this.uuid = uuid;
        this.name = name;
        this.mimeType = mimeType;
    }
    
    // Getters and Setters
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getMimeType() { return mimeType; }
    public void setMimeType(String mimeType) { this.mimeType = mimeType; }
    
    public Long getSizeBytes() { return sizeBytes; }
    public void setSizeBytes(Long sizeBytes) { this.sizeBytes = sizeBytes; }
    
    public String getChecksum() { return checksum; }
    public void setChecksum(String checksum) { this.checksum = checksum; }
    
    public String getChecksumAlgorithm() { return checksumAlgorithm; }
    public void setChecksumAlgorithm(String checksumAlgorithm) { this.checksumAlgorithm = checksumAlgorithm; }
    
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    
    public String getRetrieveLink() { return retrieveLink; }
    public void setRetrieveLink(String retrieveLink) { this.retrieveLink = retrieveLink; }
    
    public boolean isPrimary() { return primary; }
    public void setPrimary(boolean primary) { this.primary = primary; }
    
    public Integer getSequenceId() { return sequenceId; }
    public void setSequenceId(Integer sequenceId) { this.sequenceId = sequenceId; }
}
