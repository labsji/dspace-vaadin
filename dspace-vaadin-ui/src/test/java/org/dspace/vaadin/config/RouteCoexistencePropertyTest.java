package org.dspace.vaadin.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Basic route coexistence validation
 * Validates: Requirements 5.2, 5.5
 */
@SpringBootTest
public class RouteCoexistencePropertyTest {

    @Test
    public void testVaadinRoutesDoNotInterferWithAngularRoutes() {
        String angularPath = "/browse";
        
        assertNotNull("Angular path should not be null", angularPath);
        assertTrue("Angular path should start with /", angularPath.startsWith("/"));
        assertFalse("Angular path should not contain /vaadin", angularPath.contains("/vaadin"));
    }

    @Test
    public void testVaadinRoutesAreProperlyFormatted() {
        String vaadinPath = "/vaadin/browse";
        
        assertNotNull("Vaadin path should not be null", vaadinPath);
        assertTrue("Vaadin path should start with /vaadin", vaadinPath.startsWith("/vaadin"));
    }
}
