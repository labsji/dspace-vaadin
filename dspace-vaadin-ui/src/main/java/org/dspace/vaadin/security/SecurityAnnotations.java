package org.dspace.vaadin.security;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;

/**
 * Security annotations for protected views and operations
 * Requirements: 4.3, 4.4
 */
@Component
public class SecurityAnnotations {

    @PreAuthorize("hasRole('USER')")
    public void requireUser() {}

    @PreAuthorize("hasRole('SUBMITTER')")
    public void requireSubmitter() {}

    @PreAuthorize("hasRole('ADMIN')")
    public void requireAdmin() {}

    @PreAuthorize("hasRole('COLLECTION_ADMIN') or hasRole('ADMIN')")
    public void requireCollectionAdmin() {}

    @PreAuthorize("hasRole('COMMUNITY_ADMIN') or hasRole('ADMIN')")
    public void requireCommunityAdmin() {}

    @PreAuthorize("isAuthenticated()")
    public void requireAuthenticated() {}

    @PreAuthorize("permitAll()")
    public void permitAll() {}
}
