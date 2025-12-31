package org.dspace.vaadin.views;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.dspace.vaadin.dto.CommunityDTO;
import org.dspace.vaadin.service.CommunityService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * Community browse view for DSpace Vaadin UI.
 * Displays list of communities with navigation capabilities.
 */
@PageTitle("Browse Communities")
@Route(value = "communities", layout = MainLayout.class)
public class CommunityBrowseView extends VerticalLayout {

    private final CommunityService communityService;
    private Grid<CommunityDTO> grid;

    public CommunityBrowseView(@Autowired CommunityService communityService) {
        this.communityService = communityService;
        
        H2 header = new H2("Browse Communities");
        add(header);

        createGrid();
        loadCommunities();
        
        setSizeFull();
    }

    private void createGrid() {
        grid = new Grid<>(CommunityDTO.class, false);
        grid.addColumn(CommunityDTO::getName).setHeader("Name");
        grid.addColumn(CommunityDTO::getShortDescription).setHeader("Description");
        grid.addColumn(community -> community.getCollections().size()).setHeader("Collections");
        
        grid.setSizeFull();
        add(grid);
    }

    private void loadCommunities() {
        try {
            List<CommunityDTO> communities = communityService.getAllCommunities();
            grid.setItems(communities);
        } catch (Exception e) {
            // Handle service unavailable gracefully
            grid.setItems();
        }
    }
}
