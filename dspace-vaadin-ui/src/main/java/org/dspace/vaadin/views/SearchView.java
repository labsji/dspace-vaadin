package org.dspace.vaadin.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.dspace.vaadin.dto.SearchResultDTO;
import org.dspace.vaadin.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * Search view for DSpace Vaadin UI.
 * Provides search functionality with results display.
 */
@PageTitle("Search")
@Route(value = "search", layout = MainLayout.class)
public class SearchView extends VerticalLayout {

    private final SearchService searchService;
    private TextField searchField;
    private Button searchButton;
    private Grid<SearchResultDTO> resultsGrid;

    public SearchView(@Autowired SearchService searchService) {
        this.searchService = searchService;
        
        H2 header = new H2("Search DSpace");
        add(header);

        createSearchForm();
        createResultsGrid();
        
        setSizeFull();
    }

    private void createSearchForm() {
        searchField = new TextField();
        searchField.setPlaceholder("Enter search terms...");
        searchField.setWidthFull();

        searchButton = new Button("Search", e -> performSearch());
        searchButton.addClickShortcut(com.vaadin.flow.component.Key.ENTER);

        HorizontalLayout searchLayout = new HorizontalLayout(searchField, searchButton);
        searchLayout.setWidthFull();
        searchLayout.setFlexGrow(1, searchField);
        
        add(searchLayout);
    }

    private void createResultsGrid() {
        resultsGrid = new Grid<>(SearchResultDTO.class, false);
        resultsGrid.addColumn(result -> result.getQuery()).setHeader("Query");
        resultsGrid.addColumn(result -> result.getTotalResults()).setHeader("Total Results");
        resultsGrid.addColumn(result -> result.getItems() != null ? result.getItems().size() : 0).setHeader("Items Found");
        
        resultsGrid.setSizeFull();
        add(resultsGrid);
    }

    private void performSearch() {
        String query = searchField.getValue();
        if (query != null && !query.trim().isEmpty()) {
            try {
                List<SearchResultDTO> results = searchService.search(query);
                resultsGrid.setItems(results);
            } catch (Exception e) {
                // Handle service unavailable gracefully
                resultsGrid.setItems();
            }
        }
    }
}
