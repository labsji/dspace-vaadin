package org.dspace.vaadin.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.access.AccessDeniedHandlerImpl;

/**
 * Security configuration for DSpace Vaadin UI
 * Requirements: 4.1, 4.2, 4.3, 4.4
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class VaadinSecurityConfiguration {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/vaadin/login", "/vaadin/public/**").permitAll()
                .requestMatchers("/vaadin/admin/**").hasRole("ADMIN")
                .requestMatchers("/vaadin/submit/**").hasRole("SUBMITTER")
                .requestMatchers("/vaadin/**").hasRole("USER")
                .anyRequest().permitAll()
            )
            .formLogin(form -> form
                .loginPage("/vaadin/login")
                .defaultSuccessUrl("/vaadin/", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/vaadin/logout")
                .logoutSuccessUrl("/vaadin/login")
                .permitAll()
            )
            .sessionManagement(session -> session
                .maximumSessions(1)
                .maxSessionsPreventsLogin(false)
            )
            .exceptionHandling(ex -> ex
                .accessDeniedHandler(accessDeniedHandler())
            );

        return http.build();
    }

    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        AccessDeniedHandlerImpl handler = new AccessDeniedHandlerImpl();
        handler.setErrorPage("/vaadin/access-denied");
        return handler;
    }
}
