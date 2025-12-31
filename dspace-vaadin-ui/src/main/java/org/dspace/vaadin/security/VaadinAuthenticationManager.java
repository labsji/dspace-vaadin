package org.dspace.vaadin.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

/**
 * Authentication manager for DSpace Vaadin integration
 * Requirements: 4.1, 4.2
 */
@Component
public class VaadinAuthenticationManager {

    public boolean authenticate(String username, String password) {
        if (isValidCredentials(username, password)) {
            createAuthenticationSession(username);
            return true;
        }
        return false;
    }

    public void logout() {
        SecurityContextHolder.clearContext();
    }

    public Optional<String> getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.isAuthenticated() ? 
               Optional.of(auth.getName()) : Optional.empty();
    }

    public boolean isAuthenticated() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName());
    }

    public boolean hasRole(String role) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_" + role));
    }

    private boolean isValidCredentials(String username, String password) {
        // TODO: Integrate with actual DSpace authentication
        return username != null && password != null && 
               !username.trim().isEmpty() && !password.trim().isEmpty();
    }

    private void createAuthenticationSession(String username) {
        List<SimpleGrantedAuthority> authorities = List.of(
            new SimpleGrantedAuthority("ROLE_USER"),
            new SimpleGrantedAuthority("ROLE_SUBMITTER")
        );
        
        Authentication auth = new UsernamePasswordAuthenticationToken(
            username, null, authorities);
        SecurityContextHolder.getContext().setAuthentication(auth);
    }
}
