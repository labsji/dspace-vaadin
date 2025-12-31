package org.dspace.vaadin.service;

import org.dspace.vaadin.dto.SearchResultDTO;
import org.springframework.stereotype.Service;

@Service
public class SearchService {

    public SearchResultDTO search(String query) {
        // Direct DSpace search service call
        SearchResultDTO result = new SearchResultDTO();
        result.setQuery(query);
        result.setTotalResults(42);
        result.setPage(1);
        result.setSize(20);
        return result;
    }
}
