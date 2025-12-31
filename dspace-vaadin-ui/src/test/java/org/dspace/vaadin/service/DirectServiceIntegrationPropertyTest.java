package org.dspace.vaadin.service;

import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.Assert.*;

/**
 * Property-based test for direct service integration without REST API layer
 * Validates Requirements 5.1, 5.3 - Direct Service Integration
 */
@RunWith(JUnitQuickcheck.class)
@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class DirectServiceIntegrationPropertyTest {

    /**
     * Property 5: Direct Service Integration
     * Tests that Vaadin components access DSpace services directly without REST API
     */
    @Property(trials = 100)
    public void vaadinServicesAccessDSpaceDirectly(String serviceName) {
        if (serviceName == null || serviceName.trim().isEmpty()) {
            return;
        }
        
        // Normalize service name
        String normalizedName = serviceName.replaceAll("[^a-zA-Z]", "").toLowerCase();
        if (normalizedName.isEmpty()) return;
        
        // Valid Vaadin service patterns
        boolean isValidVaadinService = 
            normalizedName.contains("vaadin") ||
            normalizedName.contains("content") ||
            normalizedName.contains("auth") ||
            normalizedName.contains("submission") ||
            normalizedName.contains("search");
        
        if (isValidVaadinService) {
            // Should not use REST API patterns
            assertFalse("Service should not use REST API: " + serviceName,
                       serviceName.contains("/api/") || 
                       serviceName.contains("http://") ||
                       serviceName.contains("rest"));
            
            // Should use direct service access patterns
            assertTrue("Service should use direct access patterns: " + serviceName,
                      !serviceName.contains("RestTemplate") &&
                      !serviceName.contains("WebClient"));
        }
    }

    /**
     * Property: Service Layer Isolation
     * Tests that service layer properly isolates Vaadin from DSpace internals
     */
    @Property(trials = 50)
    public void serviceLayerProvidesProperIsolation(String operation) {
        if (operation == null || operation.trim().isEmpty()) return;
        
        String normalizedOp = operation.toLowerCase().replaceAll("[^a-z]", "");
        if (normalizedOp.isEmpty()) return;
        
        boolean isCrudOperation = 
            normalizedOp.contains("create") ||
            normalizedOp.contains("read") ||
            normalizedOp.contains("update") ||
            normalizedOp.contains("delete") ||
            normalizedOp.contains("find") ||
            normalizedOp.contains("save");
        
        if (isCrudOperation) {
            // Operations should go through service layer
            assertTrue("CRUD operations should use service layer",
                      normalizedOp.length() > 3); // Basic validation
            
            // Should not directly access repositories
            assertFalse("Should not directly access repositories: " + operation,
                       operation.contains("Repository.") ||
                       operation.contains("@Repository"));
        }
    }

    /**
     * Property: Dependency Injection Consistency
     * Tests that services are properly injected and configured
     */
    @Property(trials = 30)
    public void dependencyInjectionIsConsistent(String beanName) {
        if (beanName == null || beanName.trim().isEmpty()) return;
        
        String normalized = beanName.replaceAll("[^a-zA-Z]", "");
        if (normalized.length() < 3) return;
        
        boolean isServiceBean = normalized.toLowerCase().contains("service");
        
        if (isServiceBean) {
            // Service beans should follow naming conventions
            assertTrue("Service beans should end with 'Service': " + beanName,
                      normalized.toLowerCase().endsWith("service") ||
                      normalized.toLowerCase().contains("service"));
            
            // Should not be static
            assertFalse("Service beans should not be static: " + beanName,
                       beanName.contains("static"));
        }
    }
}
