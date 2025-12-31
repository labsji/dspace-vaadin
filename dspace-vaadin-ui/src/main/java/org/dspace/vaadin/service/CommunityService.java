package org.dspace.vaadin.service;

import org.dspace.vaadin.dto.CommunityDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service for community-related operations in Vaadin UI.
 * Provides direct integration with DSpace community services.
 */
@Service
public class CommunityService {

    /**
     * Retrieves all communities from DSpace.
     * @return List of community DTOs
     */
    public List<CommunityDTO> getAllCommunities() {
        // Mock implementation - replace with actual DSpace integration
        List<CommunityDTO> communities = new ArrayList<>();
        
        CommunityDTO community1 = new CommunityDTO();
        community1.setUuid("1");
        community1.setName("Sample Community 1");
        community1.setShortDescription("First sample community");
        community1.setCollections(new ArrayList<>());
        communities.add(community1);
        
        CommunityDTO community2 = new CommunityDTO();
        community2.setUuid("2");
        community2.setName("Sample Community 2");
        community2.setShortDescription("Second sample community");
        community2.setCollections(new ArrayList<>());
        communities.add(community2);
        
        return communities;
    }
}
