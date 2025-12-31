package org.dspace.vaadin.view;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.dspace.vaadin.dto.CommunityDTO;
import org.dspace.vaadin.service.CommunityService;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "communities", layout = MainLayout.class)
@PageTitle("Browse Communities - DSpace Vaadin")
public class CommunityBrowseView extends VerticalLayout {

    private final Grid<CommunityDTO> grid = new Grid<>(CommunityDTO.class);
    private final CommunityService communityService;

    public CommunityBrowseView(@Autowired CommunityService communityService) {
        this.communityService = communityService;
        
        add(new H2("Browse Communities"));
        
        grid.setColumns("name", "handle");
        grid.addColumn(CommunityDTO::getItemCount).setHeader("Items");
        
        // Direct service call - no REST API needed
        grid.setItems(communityService.getAllCommunities());
        
        add(grid);
        setSizeFull();
        grid.setSizeFull();
    }
}
