package org.dspace.vaadin.config;

import org.dspace.vaadin.service.VaadinAuthenticationService;
import org.dspace.vaadin.service.VaadinContentService;
import org.dspace.vaadin.service.VaadinSubmissionService;
import org.dspace.vaadin.service.impl.VaadinAuthenticationServiceImpl;
import org.dspace.vaadin.service.impl.VaadinContentServiceImpl;
import org.dspace.vaadin.service.impl.VaadinSubmissionServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Spring configuration for DSpace context integration.
 * This configuration sets up dependency injection for DSpace services
 * and configures direct Java service access without REST API layer.
 */
@Configuration
public class DSpaceIntegrationConfiguration {

    /**
     * Configures the Vaadin authentication service with DSpace integration.
     * This bean provides direct access to DSpace authentication services.
     * 
     * @return VaadinAuthenticationService implementation
     */
    @Bean
    public VaadinAuthenticationService vaadinAuthenticationService() {
        return new VaadinAuthenticationServiceImpl();
    }

    /**
     * Configures the Vaadin content service with DSpace integration.
     * This bean provides direct access to DSpace content services.
     * 
     * @return VaadinContentService implementation
     */
    @Bean
    public VaadinContentService vaadinContentService() {
        return new VaadinContentServiceImpl();
    }

    /**
     * Configures the Vaadin submission service with DSpace integration.
     * This bean provides direct access to DSpace submission services.
     * 
     * @return VaadinSubmissionService implementation
     */
    @Bean
    public VaadinSubmissionService vaadinSubmissionService() {
        return new VaadinSubmissionServiceImpl();
    }

    /**
     * Configuration for development environment.
     * This profile provides mock implementations for development and testing.
     */
    @Configuration
    @Profile("dev")
    static class DevelopmentConfiguration {
        // Development-specific beans can be added here
        // For now, using the same implementations
    }

    /**
     * Configuration for production environment.
     * This profile provides full DSpace integration for production use.
     */
    @Configuration
    @Profile("prod")
    static class ProductionConfiguration {
        // Production-specific beans can be added here
        // This would include actual DSpace service integration
    }

    /**
     * Configuration for testing environment.
     * This profile provides test-specific implementations.
     */
    @Configuration
    @Profile("test")
    static class TestConfiguration {
        // Test-specific beans can be added here
        // This would include mock implementations for testing
    }
}