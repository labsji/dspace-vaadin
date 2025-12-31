package org.dspace.vaadin.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Data Transfer Object for DSpace Items in Vaadin UI
 * Matches all data displayed in Angular UI
 */
public class ItemDTO {
    
    private String uuid;
    private String handle;
    private String name;
    private Map<String, List<String>> metadata;
    private List<BitstreamDTO> bitstreams;
    private String owningCollection;
    private List<String> collections;
    private boolean inArchive;
    private boolean discoverable;
    private boolean withdrawn;
    private LocalDateTime lastModified;
    private String submitter;
    private Integer downloadCount;
    private Integer viewCount;
    
    // Constructors
    public ItemDTO() {}
    
    public ItemDTO(String uuid, String handle, String name) {
        this.uuid = uuid;
        this.handle = handle;
        this.name = name;
    }
    
    // Getters and Setters
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    
    public String getHandle() { return handle; }
    public void setHandle(String handle) { this.handle = handle; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Map<String, List<String>> getMetadata() { return metadata; }
    public void setMetadata(Map<String, List<String>> metadata) { this.metadata = metadata; }
    
    public List<BitstreamDTO> getBitstreams() { return bitstreams; }
    public void setBitstreams(List<BitstreamDTO> bitstreams) { this.bitstreams = bitstreams; }
    
    public String getOwningCollection() { return owningCollection; }
    public void setOwningCollection(String owningCollection) { this.owningCollection = owningCollection; }
    
    public List<String> getCollections() { return collections; }
    public void setCollections(List<String> collections) { this.collections = collections; }
    
    public boolean isInArchive() { return inArchive; }
    public void setInArchive(boolean inArchive) { this.inArchive = inArchive; }
    
    public boolean isDiscoverable() { return discoverable; }
    public void setDiscoverable(boolean discoverable) { this.discoverable = discoverable; }
    
    public boolean isWithdrawn() { return withdrawn; }
    public void setWithdrawn(boolean withdrawn) { this.withdrawn = withdrawn; }
    
    public LocalDateTime getLastModified() { return lastModified; }
    public void setLastModified(LocalDateTime lastModified) { this.lastModified = lastModified; }
    
    public String getSubmitter() { return submitter; }
    public void setSubmitter(String submitter) { this.submitter = submitter; }
    
    public Integer getDownloadCount() { return downloadCount; }
    public void setDownloadCount(Integer downloadCount) { this.downloadCount = downloadCount; }
    
    public Integer getViewCount() { return viewCount; }
    public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }
}
