package org.dspace.vaadin.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Data Transfer Object for DSpace Workspace Items in Vaadin UI
 */
public class WorkspaceItemDTO {
    
    private String uuid;
    private ItemDTO item;
    private String collection;
    private String submitter;
    private LocalDateTime dateSubmitted;
    private LocalDateTime lastModified;
    private boolean multipleFiles;
    private boolean multipleTitle;
    private boolean publishedBefore;
    private Integer stage;
    private String workflowState;
    private Map<String, Object> submissionConfig;
    private List<String> errors;
    private List<String> sections;
    
    // Constructors
    public WorkspaceItemDTO() {}
    
    public WorkspaceItemDTO(String uuid, ItemDTO item, String collection) {
        this.uuid = uuid;
        this.item = item;
        this.collection = collection;
    }
    
    // Getters and Setters
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    
    public ItemDTO getItem() { return item; }
    public void setItem(ItemDTO item) { this.item = item; }
    
    public String getCollection() { return collection; }
    public void setCollection(String collection) { this.collection = collection; }
    
    public String getSubmitter() { return submitter; }
    public void setSubmitter(String submitter) { this.submitter = submitter; }
    
    public LocalDateTime getDateSubmitted() { return dateSubmitted; }
    public void setDateSubmitted(LocalDateTime dateSubmitted) { this.dateSubmitted = dateSubmitted; }
    
    public LocalDateTime getLastModified() { return lastModified; }
    public void setLastModified(LocalDateTime lastModified) { this.lastModified = lastModified; }
    
    public boolean isMultipleFiles() { return multipleFiles; }
    public void setMultipleFiles(boolean multipleFiles) { this.multipleFiles = multipleFiles; }
    
    public boolean isMultipleTitle() { return multipleTitle; }
    public void setMultipleTitle(boolean multipleTitle) { this.multipleTitle = multipleTitle; }
    
    public boolean isPublishedBefore() { return publishedBefore; }
    public void setPublishedBefore(boolean publishedBefore) { this.publishedBefore = publishedBefore; }
    
    public Integer getStage() { return stage; }
    public void setStage(Integer stage) { this.stage = stage; }
    
    public String getWorkflowState() { return workflowState; }
    public void setWorkflowState(String workflowState) { this.workflowState = workflowState; }
    
    public Map<String, Object> getSubmissionConfig() { return submissionConfig; }
    public void setSubmissionConfig(Map<String, Object> submissionConfig) { this.submissionConfig = submissionConfig; }
    
    public List<String> getErrors() { return errors; }
    public void setErrors(List<String> errors) { this.errors = errors; }
    
    public List<String> getSections() { return sections; }
    public void setSections(List<String> sections) { this.sections = sections; }
}
