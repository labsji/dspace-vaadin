package org.dspace.vaadin.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Data Transfer Object for DSpace Users in Vaadin UI
 */
public class UserDTO {
    
    private String uuid;
    private String email;
    private String firstName;
    private String lastName;
    private String fullName;
    private boolean active;
    private boolean requireCertificate;
    private boolean selfRegistered;
    private LocalDateTime lastActive;
    private String language;
    private List<String> groups;
    private List<String> roles;
    
    // Constructors
    public UserDTO() {}
    
    public UserDTO(String uuid, String email, String fullName) {
        this.uuid = uuid;
        this.email = email;
        this.fullName = fullName;
    }
    
    // Getters and Setters
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    
    public boolean isRequireCertificate() { return requireCertificate; }
    public void setRequireCertificate(boolean requireCertificate) { this.requireCertificate = requireCertificate; }
    
    public boolean isSelfRegistered() { return selfRegistered; }
    public void setSelfRegistered(boolean selfRegistered) { this.selfRegistered = selfRegistered; }
    
    public LocalDateTime getLastActive() { return lastActive; }
    public void setLastActive(LocalDateTime lastActive) { this.lastActive = lastActive; }
    
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    
    public List<String> getGroups() { return groups; }
    public void setGroups(List<String> groups) { this.groups = groups; }
    
    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }
}
