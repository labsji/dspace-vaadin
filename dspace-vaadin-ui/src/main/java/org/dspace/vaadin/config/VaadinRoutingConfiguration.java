package org.dspace.vaadin.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Configuration class for handling routing between Vaadin UI and existing Angular UI.
 * Ensures that /vaadin paths are routed to Vaadin components while preserving
 * existing Angular routes.
 */
@Configuration
public class VaadinRoutingConfiguration {

    /**
     * Route manager filter that handles path-based routing for Vaadin UI.
     * This filter ensures that requests to /vaadin paths are properly handled
     * by the Vaadin framework while allowing other paths to continue to the
     * existing Angular UI.
     */
    @Bean
    public FilterRegistrationBean<VaadinRouteFilter> vaadinRouteFilter() {
        FilterRegistrationBean<VaadinRouteFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new VaadinRouteFilter());
        registrationBean.addUrlPatterns("/*");
        registrationBean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        registrationBean.setName("vaadinRouteFilter");
        return registrationBean;
    }

    /**
     * Custom filter that manages route separation between Vaadin and Angular UIs.
     * This filter implements the route coexistence requirement by ensuring
     * proper path-based routing.
     */
    public static class VaadinRouteFilter extends OncePerRequestFilter {

        @Override
        protected void doFilterInternal(HttpServletRequest request, 
                                      HttpServletResponse response, 
                                      FilterChain filterChain) throws ServletException, IOException {
            
            String requestPath = request.getRequestURI();
            String contextPath = request.getContextPath();
            
            // Remove context path to get the actual request path
            if (contextPath != null && !contextPath.isEmpty()) {
                requestPath = requestPath.substring(contextPath.length());
            }
            
            // Check if this is a Vaadin-specific request
            if (isVaadinRequest(requestPath)) {
                // Set attributes to indicate this is a Vaadin request
                request.setAttribute("vaadin.request", true);
                
                // Add headers for Vaadin processing
                response.setHeader("X-Vaadin-UI", "true");
            } else {
                // Mark as non-Vaadin request to preserve Angular routing
                request.setAttribute("angular.request", true);
            }
            
            // Continue with the filter chain
            filterChain.doFilter(request, response);
        }

        /**
         * Determines if a request should be handled by the Vaadin UI.
         * This method implements the routing logic that separates Vaadin
         * and Angular requests based on path prefixes.
         */
        private boolean isVaadinRequest(String requestPath) {
            // Handle Vaadin-specific paths
            if (requestPath.startsWith("/vaadin/")) {
                return true;
            }
            
            // Handle Vaadin framework resources
            if (requestPath.startsWith("/VAADIN/") || 
                requestPath.startsWith("/vaadinServlet/") ||
                requestPath.startsWith("/frontend/")) {
                return true;
            }
            
            // Handle Vaadin push requests
            if (requestPath.contains("/PUSH")) {
                return true;
            }
            
            // All other paths should go to Angular UI
            return false;
        }
    }
}