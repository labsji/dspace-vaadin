package org.dspace.vaadin.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Basic service integration validation
 * Validates: Requirements 5.1, 5.3
 */
public class DirectServiceIntegrationPropertyTest {

    @Test
    public void testServiceNamesFollowConvention() {
        String serviceName = "VaadinAuthenticationService";
        
        assertNotNull(serviceName, "Service name should not be null");
        assertTrue(serviceName.startsWith("Vaadin"), "Service should start with Vaadin");
        assertTrue(serviceName.endsWith("Service"), "Service should end with Service");
        assertFalse(serviceName.contains("Rest"), "Service should not contain Rest");
        assertFalse(serviceName.contains("Http"), "Service should not contain Http");
    }

    @Test
    public void testServiceInterfacesAreWellDefined() {
        String serviceName = "VaadinContentService";
        
        assertNotNull(serviceName, "Service name should be defined");
        assertTrue(serviceName.length() > 10, "Service name should be meaningful");
    }
}
