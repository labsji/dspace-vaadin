package org.dspace.vaadin;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class for DSpace Vaadin UI.
 * This class bootstraps the Vaadin application with Spring Boot integration
 * and configures the application for DSpace backend integration.
 */
@SpringBootApplication
@Theme(value = "dspace-vaadin")
public class DSpaceVaadinApplication implements AppShellConfigurator {

    /**
     * Main method to start the DSpace Vaadin application.
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(DSpaceVaadinApplication.class, args);
    }
}