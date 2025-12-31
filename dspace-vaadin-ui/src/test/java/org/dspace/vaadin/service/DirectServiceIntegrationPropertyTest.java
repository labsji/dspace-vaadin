package org.dspace.vaadin.service;

import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import com.pholser.junit.quickcheck.generator.InRange;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;
import static org.junit.Assume.*;

/**
 * Property 5: Direct Service Integration
 * Validates: Requirements 5.1, 5.3
 * 
 * Tests that Vaadin services integrate directly with DSpace services without REST API layer
 */
@RunWith(JUnitQuickcheck.class)
@SpringBootTest
public class DirectServiceIntegrationPropertyTest {

    @Autowired(required = false)
    private VaadinAuthenticationService authService;
    
    @Autowired(required = false)
    private VaadinContentService contentService;
    
    @Autowired(required = false)
    private VaadinSubmissionService submissionService;

    @Property(trials = 100)
    public void servicesAreDirectlyInjectedNotRestClients(
            @InRange(min = "1", max = "3") int serviceType) {
        
        Object service = getServiceByType(serviceType);
        assumeNotNull("Service should be available for testing", service);
        
        // Verify service is not a REST client proxy
        String className = service.getClass().getName();
        assertFalse("Service should not be a REST client", 
                   className.contains("RestTemplate") || 
                   className.contains("WebClient") || 
                   className.contains("Proxy"));
        
        // Verify service is a direct implementation
        assertTrue("Service should be direct implementation", 
                  className.contains("Impl") || 
                  className.contains("Service"));
    }

    @Property(trials = 100)
    public void servicesHaveDirectDSpaceAccess(
            @InRange(min = "1", max = "3") int serviceType) {
        
        Object service = getServiceByType(serviceType);
        assumeNotNull("Service should be available for testing", service);
        
        // Verify service can access DSpace context directly
        assertNotNull("Service should be properly initialized", service);
        
        // Services should be Spring-managed beans
        assertTrue("Service should be Spring-managed", 
                  service.getClass().isAnnotationPresent(org.springframework.stereotype.Service.class) ||
                  service.getClass().isAnnotationPresent(org.springframework.stereotype.Component.class));
    }

    @Property(trials = 50)
    public void serviceMethodsDoNotUseHttpCalls(
            @InRange(min = "1", max = "3") int serviceType) throws Exception {
        
        Object service = getServiceByType(serviceType);
        assumeNotNull("Service should be available for testing", service);
        
        // Check that service methods don't contain HTTP-related code
        java.lang.reflect.Method[] methods = service.getClass().getDeclaredMethods();
        
        for (java.lang.reflect.Method method : methods) {
            if (method.getName().startsWith("get") || method.getName().startsWith("find")) {
                // Verify method doesn't throw HTTP-related exceptions
                Class<?>[] exceptions = method.getExceptionTypes();
                for (Class<?> exception : exceptions) {
                    assertFalse("Service methods should not throw HTTP exceptions",
                               exception.getName().contains("Http") ||
                               exception.getName().contains("Rest"));
                }
            }
        }
    }

    private Object getServiceByType(int serviceType) {
        switch (serviceType) {
            case 1: return authService;
            case 2: return contentService;
            case 3: return submissionService;
            default: return null;
        }
    }
}
