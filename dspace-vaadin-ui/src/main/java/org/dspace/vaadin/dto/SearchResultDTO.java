package org.dspace.vaadin.dto;

import java.util.List;
import java.util.Map;

/**
 * Data Transfer Object for Search Results in Vaadin UI
 */
public class SearchResultDTO {
    
    private List<ItemDTO> items;
    private List<CommunityDTO> communities;
    private List<CollectionDTO> collections;
    private Map<String, List<FacetValueDTO>> facets;
    private long totalResults;
    private int page;
    private int size;
    private String query;
    private List<String> appliedFilters;
    private String sortField;
    private String sortDirection;
    
    // Constructors
    public SearchResultDTO() {}
    
    public SearchResultDTO(List<ItemDTO> items, long totalResults) {
        this.items = items;
        this.totalResults = totalResults;
    }
    
    // Getters and Setters
    public List<ItemDTO> getItems() { return items; }
    public void setItems(List<ItemDTO> items) { this.items = items; }
    
    public List<CommunityDTO> getCommunities() { return communities; }
    public void setCommunities(List<CommunityDTO> communities) { this.communities = communities; }
    
    public List<CollectionDTO> getCollections() { return collections; }
    public void setCollections(List<CollectionDTO> collections) { this.collections = collections; }
    
    public Map<String, List<FacetValueDTO>> getFacets() { return facets; }
    public void setFacets(Map<String, List<FacetValueDTO>> facets) { this.facets = facets; }
    
    public long getTotalResults() { return totalResults; }
    public void setTotalResults(long totalResults) { this.totalResults = totalResults; }
    
    // Alias for Spring Data compatibility
    public Long getTotalElements() { return totalResults; }
    public void setTotalElements(Long totalElements) { this.totalResults = totalElements != null ? totalElements : 0; }
    
    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }
    
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
    
    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
    
    public List<String> getAppliedFilters() { return appliedFilters; }
    public void setAppliedFilters(List<String> appliedFilters) { this.appliedFilters = appliedFilters; }
    
    public String getSortField() { return sortField; }
    public void setSortField(String sortField) { this.sortField = sortField; }
    
    public String getSortDirection() { return sortDirection; }
    public void setSortDirection(String sortDirection) { this.sortDirection = sortDirection; }
}

/**
 * Data Transfer Object for Search Facet Values
 */
class FacetValueDTO {
    private String value;
    private long count;
    private boolean selected;
    
    public FacetValueDTO() {}
    
    public FacetValueDTO(String value, long count) {
        this.value = value;
        this.count = count;
    }
    
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    
    public long getCount() { return count; }
    public void setCount(long count) { this.count = count; }
    
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
}
