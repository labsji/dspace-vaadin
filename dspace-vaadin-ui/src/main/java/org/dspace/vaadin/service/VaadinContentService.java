package org.dspace.vaadin.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service interface for Vaadin-DSpace content integration.
 * This service provides direct Java access to DSpace content services
 * without requiring REST API layer.
 */
public interface VaadinContentService {

    /**
     * Gets all top-level communities in the repository.
     * 
     * @return List of top-level communities
     */
    List<Object> getTopLevelCommunities(); // Using Object for now, will be Community

    /**
     * Gets all collections within a specific community.
     * 
     * @param community The community to get collections from
     * @return List of collections in the community
     */
    List<Object> getCollections(Object community); // Using Object for now, will be Collection

    /**
     * Gets items from a specific collection with pagination.
     * 
     * @param collection The collection to get items from
     * @param offset The starting offset for pagination
     * @param limit The maximum number of items to return
     * @return List of items in the collection
     */
    List<Object> getItems(Object collection, int offset, int limit); // Using Object for now, will be Item

    /**
     * Gets a specific item by its UUID.
     * 
     * @param id The UUID of the item to retrieve
     * @return Optional containing the item, or empty if not found
     */
    Optional<Object> getItem(UUID id); // Using Object for now, will be Item

    /**
     * Performs a search query and returns results.
     * 
     * @param query The search query string
     * @param filters List of filters to apply to the search
     * @param offset The starting offset for pagination
     * @param limit The maximum number of results to return
     * @return Search results object containing items and metadata
     */
    Object search(String query, List<String> filters, int offset, int limit); // Using Object for now, will be SearchResults

    /**
     * Gets the total count of items in a collection.
     * 
     * @param collection The collection to count items for
     * @return Total number of items in the collection
     */
    long getItemCount(Object collection);

    /**
     * Gets metadata for a specific item.
     * 
     * @param item The item to get metadata for
     * @return Map of metadata field names to values
     */
    java.util.Map<String, List<String>> getItemMetadata(Object item);

    /**
     * Gets bitstreams (files) associated with an item.
     * 
     * @param item The item to get bitstreams for
     * @return List of bitstreams associated with the item
     */
    List<Object> getItemBitstreams(Object item); // Using Object for now, will be Bitstream
}