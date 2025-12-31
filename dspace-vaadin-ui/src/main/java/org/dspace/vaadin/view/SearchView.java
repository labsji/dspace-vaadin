package org.dspace.vaadin.view;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.dspace.vaadin.dto.SearchResultDTO;

@Route(value = "search", layout = MainLayout.class)
@PageTitle("Search - DSpace Vaadin")
public class SearchView extends VerticalLayout {

    private final TextField searchField = new TextField();
    private final Button searchButton = new Button("Search");
    private final Grid<SearchResultDTO> resultsGrid = new Grid<>(SearchResultDTO.class);

    public SearchView() {
        add(new H2("Search Repository"));
        
        searchField.setPlaceholder("Enter search terms...");
        searchField.setWidthFull();
        
        var searchLayout = new HorizontalLayout(searchField, searchButton);
        searchLayout.setWidthFull();
        searchLayout.expand(searchField);
        
        resultsGrid.setColumns("query", "totalResults");
        resultsGrid.addColumn(SearchResultDTO::getPage).setHeader("Page");
        
        add(searchLayout, resultsGrid);
        setSizeFull();
        resultsGrid.setSizeFull();
        
        searchButton.addClickListener(e -> performSearch());
    }

    private void performSearch() {
        // TODO: Implement search functionality
    }
}
