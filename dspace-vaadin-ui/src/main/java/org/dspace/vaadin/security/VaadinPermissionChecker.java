package org.dspace.vaadin.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * Permission checking utilities for role-based access control
 * Requirements: 4.3, 4.4
 */
@Component
public class VaadinPermissionChecker {

    public boolean canRead(Object dspaceObject) {
        return isAuthenticated() || isPubliclyReadable(dspaceObject);
    }

    public boolean canWrite(Object dspaceObject) {
        return hasRole("SUBMITTER") && isOwnerOrAdmin(dspaceObject);
    }

    public boolean canDelete(Object dspaceObject) {
        return hasRole("ADMIN") || (hasRole("SUBMITTER") && isOwner(dspaceObject));
    }

    public boolean canSubmit(Object collection) {
        return hasRole("SUBMITTER");
    }

    public boolean canAdminister(Object dspaceObject) {
        return hasRole("ADMIN");
    }

    public boolean canManageCollection(Object collection) {
        return hasRole("ADMIN") || hasRole("COLLECTION_ADMIN");
    }

    public boolean canManageCommunity(Object community) {
        return hasRole("ADMIN") || hasRole("COMMUNITY_ADMIN");
    }

    private boolean isAuthenticated() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName());
    }

    private boolean hasRole(String role) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_" + role));
    }

    private boolean isPubliclyReadable(Object dspaceObject) {
        // TODO: Check DSpace object's discoverable flag
        return true; // Default to public for now
    }

    private boolean isOwnerOrAdmin(Object dspaceObject) {
        return hasRole("ADMIN") || isOwner(dspaceObject);
    }

    private boolean isOwner(Object dspaceObject) {
        // TODO: Check if current user is owner of DSpace object
        return false; // Conservative default
    }
}
