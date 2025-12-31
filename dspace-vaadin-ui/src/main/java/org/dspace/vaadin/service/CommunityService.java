package org.dspace.vaadin.service;

import org.dspace.vaadin.dto.CommunityDTO;
import org.dspace.vaadin.converter.DSpaceToVaadinConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommunityService {

    @Autowired
    private DSpaceToVaadinConverter converter;

    public List<CommunityDTO> getAllCommunities() {
        // Direct DSpace service call - mock for now
        return createMockCommunities();
    }

    private List<CommunityDTO> createMockCommunities() {
        var comm1 = new CommunityDTO("123456789/1", "Science & Technology", "Research in science and technology");
        comm1.setItemCount(150);
        
        var comm2 = new CommunityDTO("123456789/2", "Arts & Humanities", "Cultural and artistic works");
        comm2.setItemCount(89);
        
        var comm3 = new CommunityDTO("123456789/3", "Social Sciences", "Social research and studies");
        comm3.setItemCount(203);
        
        return List.of(comm1, comm2, comm3);
    }
}
