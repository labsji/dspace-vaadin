package org.dspace.vaadin.dto;

import java.util.List;
import java.util.Map;

/**
 * Data Transfer Object for DSpace Communities in Vaadin UI
 */
public class CommunityDTO {
    
    private String uuid;
    private String handle;
    private String name;
    private String shortDescription;
    private String introductoryText;
    private String copyrightText;
    private String sidebarText;
    private Map<String, List<String>> metadata;
    private List<CommunityDTO> subcommunities;
    private List<CollectionDTO> collections;
    private String parentCommunity;
    private BitstreamDTO logo;
    private Integer itemCount;
    
    // Constructors
    public CommunityDTO() {}
    
    public CommunityDTO(String uuid, String handle, String name) {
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
    
    public String getShortDescription() { return shortDescription; }
    public void setShortDescription(String shortDescription) { this.shortDescription = shortDescription; }
    
    public String getIntroductoryText() { return introductoryText; }
    public void setIntroductoryText(String introductoryText) { this.introductoryText = introductoryText; }
    
    public String getCopyrightText() { return copyrightText; }
    public void setCopyrightText(String copyrightText) { this.copyrightText = copyrightText; }
    
    public String getSidebarText() { return sidebarText; }
    public void setSidebarText(String sidebarText) { this.sidebarText = sidebarText; }
    
    public Map<String, List<String>> getMetadata() { return metadata; }
    public void setMetadata(Map<String, List<String>> metadata) { this.metadata = metadata; }
    
    public List<CommunityDTO> getSubcommunities() { return subcommunities; }
    public void setSubcommunities(List<CommunityDTO> subcommunities) { this.subcommunities = subcommunities; }
    
    public List<CollectionDTO> getCollections() { return collections; }
    public void setCollections(List<CollectionDTO> collections) { this.collections = collections; }
    
    public String getParentCommunity() { return parentCommunity; }
    public void setParentCommunity(String parentCommunity) { this.parentCommunity = parentCommunity; }
    
    public BitstreamDTO getLogo() { return logo; }
    public void setLogo(BitstreamDTO logo) { this.logo = logo; }
    
    public Integer getItemCount() { return itemCount; }
    public void setItemCount(Integer itemCount) { this.itemCount = itemCount; }
}
