package org.dspace.vaadin.service;

import java.util.Optional;

/**
 * Service interface for Vaadin-DSpace authentication integration.
 * This service provides direct Java access to DSpace authentication
 * functionality without requiring REST API serialization.
 */
public interface VaadinAuthenticationService {

    /**
     * Gets the currently authenticated user.
     * 
     * @return Optional containing the current user, or empty if not authenticated
     */
    Optional<Object> getCurrentUser(); // Using Object for now, will be EPerson when DSpace API is available

    /**
     * Authenticates a user with username and password.
     * 
     * @param username The username to authenticate
     * @param password The password to authenticate
     * @return true if authentication successful, false otherwise
     */
    boolean authenticate(String username, String password);

    /**
     * Logs out the current user and invalidates the session.
     */
    void logout();

    /**
     * Checks if the current user has permission to perform an action on an object.
     * 
     * @param object The DSpace object to check permissions for
     * @param action The action to check permission for
     * @return true if user has permission, false otherwise
     */
    boolean hasPermission(Object object, int action); // Using Object for now, will be DSpaceObject

    /**
     * Checks if a user is currently authenticated.
     * 
     * @return true if user is authenticated, false otherwise
     */
    boolean isAuthenticated();

    /**
     * Gets the current user's session timeout in minutes.
     * 
     * @return session timeout in minutes
     */
    int getSessionTimeout();

    /**
     * Refreshes the current user's session to prevent timeout.
     */
    void refreshSession();
}