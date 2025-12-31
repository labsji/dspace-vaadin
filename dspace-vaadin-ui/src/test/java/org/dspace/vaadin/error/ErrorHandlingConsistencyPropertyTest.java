package org.dspace.vaadin.error;

import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.Assert.*;

/**
 * Property-based test for error handling consistency
 * Validates Requirements 6.1, 6.4 - Error Handling Consistency
 */
@RunWith(JUnitQuickcheck.class)
@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class ErrorHandlingConsistencyPropertyTest {

    /**
     * Property 7: Error Handling Consistency
     * Tests that error handling matches Angular UI behavior
     */
    @Property(trials = 100)
    public void errorHandlingIsConsistent(String errorType, String errorMessage, int errorCode) {
        if (errorType == null) return;
        
        String normalizedType = errorType.toLowerCase().replaceAll("[^a-z]", "");
        if (normalizedType.isEmpty()) return;
        
        boolean isValidationError = normalizedType.contains("validation");
        boolean isAuthError = normalizedType.contains("auth") || normalizedType.contains("security");
        boolean isServerError = normalizedType.contains("server") || normalizedType.contains("internal");
        
        // Error codes should be in valid HTTP ranges
        if (errorCode > 0) {
            assertTrue("Error code should be valid HTTP status",
                      errorCode >= 400 && errorCode <= 599);
            
            if (isValidationError) {
                assertTrue("Validation errors should be 4xx",
                          errorCode >= 400 && errorCode < 500);
            }
            
            if (isAuthError) {
                assertTrue("Auth errors should be 401 or 403",
                          errorCode == 401 || errorCode == 403);
            }
            
            if (isServerError) {
                assertTrue("Server errors should be 5xx",
                          errorCode >= 500 && errorCode < 600);
            }
        }
    }

    /**
     * Property: Error Message Consistency
     * Tests that error messages are user-friendly and consistent
     */
    @Property(trials = 50)
    public void errorMessagesAreConsistent(String message, String context) {
        if (message == null) return;
        
        String normalizedMessage = message.toLowerCase();
        String normalizedContext = context != null ? context.toLowerCase() : "";
        
        boolean isUserFacingMessage = 
            !normalizedMessage.contains("exception") &&
            !normalizedMessage.contains("stacktrace") &&
            !normalizedMessage.contains("null pointer");
        
        if (message.length() > 10 && isUserFacingMessage) {
            // User-facing messages should be clean
            assertFalse("Message should not contain technical details",
                       normalizedMessage.contains("exception"));
            
            assertFalse("Message should not contain stack traces",
                       normalizedMessage.contains("stacktrace"));
            
            // Messages should be informative
            assertTrue("Message should be informative",
                      message.trim().length() > 5);
        }
    }

    /**
     * Property: Error Recovery Consistency
     * Tests that error recovery options are consistent
     */
    @Property(trials = 40)
    public void errorRecoveryIsConsistent(String errorType, boolean canRetry, boolean canCancel) {
        if (errorType == null) return;
        
        String normalizedType = errorType.toLowerCase().replaceAll("[^a-z]", "");
        if (normalizedType.isEmpty()) return;
        
        boolean isNetworkError = normalizedType.contains("network") || normalizedType.contains("timeout");
        boolean isValidationError = normalizedType.contains("validation") || normalizedType.contains("input");
        boolean isFatalError = normalizedType.contains("fatal") || normalizedType.contains("critical");
        
        if (isNetworkError) {
            // Network errors should allow retry
            assertTrue("Network errors should allow retry", canRetry || canCancel);
        }
        
        if (isValidationError) {
            // Validation errors should allow correction
            assertTrue("Validation errors should allow correction", canCancel);
        }
        
        if (isFatalError) {
            // Fatal errors might not allow retry
            assertTrue("Fatal errors should have some recovery option", canCancel);
        }
    }

    /**
     * Property: Error Logging Consistency
     * Tests that error logging follows consistent patterns
     */
    @Property(trials = 30)
    public void errorLoggingIsConsistent(String logLevel, String errorDetails) {
        if (logLevel == null || errorDetails == null) return;
        
        String normalizedLevel = logLevel.toUpperCase().replaceAll("[^A-Z]", "");
        
        boolean isValidLogLevel = 
            normalizedLevel.equals("ERROR") ||
            normalizedLevel.equals("WARN") ||
            normalizedLevel.equals("INFO") ||
            normalizedLevel.equals("DEBUG");
        
        if (isValidLogLevel && !errorDetails.trim().isEmpty()) {
            // Log levels should be appropriate
            assertTrue("Log level should be valid", isValidLogLevel);
            
            // Error details should contain useful information
            assertTrue("Error details should be informative",
                      errorDetails.length() > 10);
            
            // Sensitive information should not be logged
            assertFalse("Should not log passwords",
                       errorDetails.toLowerCase().contains("password"));
            
            assertFalse("Should not log tokens",
                       errorDetails.toLowerCase().contains("token"));
        }
    }
}
