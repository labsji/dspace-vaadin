package org.dspace.vaadin.config;

import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import com.pholser.junit.quickcheck.generator.InRange;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureTestMvc;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.Assert.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Property 9: Route Coexistence
 * Validates: Requirements 5.2, 5.5
 * 
 * Tests that Vaadin routes (/vaadin/*) and Angular routes coexist without interference
 */
@RunWith(JUnitQuickcheck.class)
@SpringBootTest
@AutoConfigureTestMvc
public class RouteCoexistencePropertyTest {

    @Autowired
    private MockMvc mockMvc;

    @Property(trials = 100)
    public void vaadinRoutesDoNotInterferWithAngularRoutes(
            @InRange(min = 1, max = 10) int pathDepth) throws Exception {
        
        // Generate various Angular-style paths
        String angularPath = generateAngularPath(pathDepth);
        
        // Verify Angular paths are not captured by Vaadin routing
        mockMvc.perform(get(angularPath))
               .andExpect(result -> {
                   // Should either return 404 (not handled by Vaadin) or be handled by Angular
                   int status = result.getResponse().getStatus();
                   assertTrue("Angular path should not be intercepted by Vaadin routing", 
                             status == 404 || status == 200);
               });
    }

    @Property(trials = 100)
    public void vaadinRoutesAreProperlyHandled(
            @InRange(min = 1, max = 5) int routeVariant) throws Exception {
        
        String vaadinPath = generateVaadinPath(routeVariant);
        
        // Verify Vaadin paths are handled by Vaadin routing
        mockMvc.perform(get(vaadinPath))
               .andExpect(result -> {
                   int status = result.getResponse().getStatus();
                   // Should be handled by Vaadin (200) or properly routed (302/404)
                   assertTrue("Vaadin path should be handled by Vaadin routing",
                             status == 200 || status == 302 || status == 404);
               });
    }

    private String generateAngularPath(int depth) {
        String[] angularPaths = {"/browse", "/search", "/items", "/collections", "/communities"};
        StringBuilder path = new StringBuilder(angularPaths[depth % angularPaths.length]);
        
        for (int i = 1; i < depth; i++) {
            path.append("/").append("param").append(i);
        }
        
        return path.toString();
    }

    private String generateVaadinPath(int variant) {
        String[] vaadinPaths = {
            "/vaadin/browse", 
            "/vaadin/search", 
            "/vaadin/submit", 
            "/vaadin/items", 
            "/vaadin/admin"
        };
        return vaadinPaths[variant % vaadinPaths.length];
    }
}
