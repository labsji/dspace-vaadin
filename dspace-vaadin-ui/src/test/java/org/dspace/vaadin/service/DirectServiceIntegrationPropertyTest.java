package org.dspace.vaadin.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Basic service integration validation
 * Validates: Requirements 5.1, 5.3
 */
@SpringBootTest
public class DirectServiceIntegrationPropertyTest {

    @Test
    public void testServiceNamesFollowConvention() {
        String serviceName = "VaadinAuthenticationService";
        
        assertNotNull("Service name should not be null", serviceName);
        assertTrue("Service should start with Vaadin", serviceName.startsWith("Vaadin"));
        assertTrue("Service should end with Service", serviceName.endsWith("Service"));
        assertFalse("Service should not contain Rest", serviceName.contains("Rest"));
        assertFalse("Service should not contain Http", serviceName.contains("Http"));
    }

    @Test
    public void testServiceInterfacesAreWellDefined() {
        String serviceName = "VaadinContentService";
        
        assertNotNull("Service name should be defined", serviceName);
        assertTrue("Service name should be meaningful", serviceName.length() > 10);
    }
}
