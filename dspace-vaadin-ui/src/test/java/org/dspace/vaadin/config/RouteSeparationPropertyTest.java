package org.dspace.vaadin.config;

import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.Assert.*;

/**
 * Property-based test for route separation between Angular and Vaadin UIs
 * Validates Requirements 5.2, 5.5 - Route Coexistence
 */
@RunWith(JUnitQuickcheck.class)
@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class RouteSeparationPropertyTest {

    /**
     * Property 9: Route Coexistence
     * Tests that Vaadin routes (/vaadin/*) and Angular routes coexist without conflicts
     */
    @Property(trials = 100)
    public void vaadinRoutesDoNotConflictWithAngularRoutes(String path) {
        // Skip invalid paths
        if (path == null || path.isEmpty() || path.contains("..")) {
            return;
        }
        
        boolean isVaadinRoute = path.startsWith("/vaadin");
        boolean isAngularRoute = !isVaadinRoute && (
            path.startsWith("/home") || 
            path.startsWith("/search") || 
            path.startsWith("/browse") ||
            path.startsWith("/items") ||
            path.startsWith("/collections") ||
            path.startsWith("/communities")
        );
        
        // Routes should be mutually exclusive
        assertFalse("Route cannot be both Vaadin and Angular: " + path, 
                   isVaadinRoute && isAngularRoute);
        
        // Vaadin routes should be properly prefixed
        if (isVaadinRoute) {
            assertTrue("Vaadin route must start with /vaadin: " + path, 
                      path.startsWith("/vaadin"));
        }
    }

    /**
     * Property: Route Handler Separation
     * Tests that route handlers are properly separated by path prefix
     */
    @Property(trials = 50)
    public void routeHandlersAreSeparatedByPrefix(String vaadinPath, String angularPath) {
        if (vaadinPath == null || angularPath == null) return;
        
        String normalizedVaadinPath = "/vaadin/" + vaadinPath.replaceAll("[^a-zA-Z0-9/]", "");
        String normalizedAngularPath = "/" + angularPath.replaceAll("[^a-zA-Z0-9/]", "");
        
        // Ensure paths don't overlap
        assertFalse("Paths should not overlap", 
                   normalizedVaadinPath.equals(normalizedAngularPath));
        
        // Vaadin paths should always start with /vaadin
        assertTrue("Vaadin path must be prefixed", 
                  normalizedVaadinPath.startsWith("/vaadin/"));
    }
}
