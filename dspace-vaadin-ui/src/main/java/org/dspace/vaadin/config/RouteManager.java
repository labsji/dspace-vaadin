package org.dspace.vaadin.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Route manager component that handles /vaadin prefix routing.
 * This class ensures that Vaadin routes coexist with existing DSpace routing
 * without affecting Angular UI functionality.
 */
@Component
public class RouteManager implements WebMvcConfigurer {

    /**
     * Configure view controllers for Vaadin routing.
     * This method sets up the routing infrastructure to handle /vaadin paths
     * while preserving existing Angular routes.
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Configure default Vaadin route
        registry.addViewController("/vaadin").setViewName("forward:/vaadin/");
        
        // Ensure Angular routes are not affected by adding explicit exclusions
        // This preserves existing DSpace routing behavior
        registry.addViewController("/").setViewName("forward:/index.html");
        registry.addViewController("/browse/**").setViewName("forward:/index.html");
        registry.addViewController("/search/**").setViewName("forward:/index.html");
        registry.addViewController("/submit/**").setViewName("forward:/index.html");
        registry.addViewController("/admin/**").setViewName("forward:/index.html");
    }

    /**
     * Checks if a given path should be handled by the Vaadin UI.
     * This method implements the route separation logic required for
     * coexistence with the Angular UI.
     * 
     * @param path The request path to check
     * @return true if the path should be handled by Vaadin, false otherwise
     */
    public boolean isVaadinPath(String path) {
        if (path == null) {
            return false;
        }
        
        // Normalize path
        String normalizedPath = path.startsWith("/") ? path : "/" + path;
        
        // Check for Vaadin-specific paths
        return normalizedPath.startsWith("/vaadin/") || 
               normalizedPath.equals("/vaadin") ||
               normalizedPath.startsWith("/VAADIN/") ||
               normalizedPath.startsWith("/frontend/") ||
               normalizedPath.contains("/PUSH");
    }

    /**
     * Gets the Vaadin-specific path by removing the /vaadin prefix.
     * This method helps in routing within the Vaadin application.
     * 
     * @param fullPath The full request path
     * @return The path without the /vaadin prefix
     */
    public String getVaadinPath(String fullPath) {
        if (fullPath == null || !isVaadinPath(fullPath)) {
            return "/";
        }
        
        if (fullPath.startsWith("/vaadin/")) {
            return fullPath.substring("/vaadin".length());
        } else if (fullPath.equals("/vaadin")) {
            return "/";
        }
        
        return fullPath;
    }
}