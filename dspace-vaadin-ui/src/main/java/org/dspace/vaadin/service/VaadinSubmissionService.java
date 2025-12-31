package org.dspace.vaadin.service;

import java.io.InputStream;
import java.util.List;

/**
 * Service interface for Vaadin-DSpace submission integration.
 * This service provides direct Java access to DSpace submission workflows
 * without requiring REST API layer.
 */
public interface VaadinSubmissionService {

    /**
     * Creates a new workspace item for submission.
     * 
     * @param collection The collection to submit to
     * @param submitter The user submitting the item
     * @return The created workspace item
     */
    Object createWorkspaceItem(Object collection, Object submitter); // Using Object for now, will be WorkspaceItem

    /**
     * Updates metadata for a workspace item.
     * 
     * @param item The workspace item to update
     * @param metadata List of metadata values to set
     */
    void updateMetadata(Object item, List<Object> metadata); // Using Object for now, will be MetadataValue

    /**
     * Adds a bitstream (file) to a workspace item.
     * 
     * @param item The workspace item to add the file to
     * @param content The file content as an InputStream
     * @param filename The name of the file
     * @return The created bitstream
     */
    Object addBitstream(Object item, InputStream content, String filename); // Using Object for now, will be Bitstream

    /**
     * Submits a workspace item for review, converting it to a workflow item.
     * 
     * @param item The workspace item to submit
     * @return The created workflow item
     */
    Object submitForReview(Object item); // Using Object for now, will be WorkflowItem

    /**
     * Gets the submission steps for a specific collection.
     * 
     * @param collection The collection to get submission steps for
     * @return List of submission steps
     */
    List<Object> getSubmissionSteps(Object collection); // Using Object for now, will be SubmissionStep

    /**
     * Validates metadata for a workspace item.
     * 
     * @param item The workspace item to validate
     * @return List of validation errors, empty if valid
     */
    List<String> validateMetadata(Object item);

    /**
     * Gets the current step in the submission process for a workspace item.
     * 
     * @param item The workspace item
     * @return The current step number
     */
    int getCurrentStep(Object item);

    /**
     * Advances a workspace item to the next submission step.
     * 
     * @param item The workspace item to advance
     * @return true if successfully advanced, false otherwise
     */
    boolean advanceToNextStep(Object item);

    /**
     * Goes back to the previous submission step.
     * 
     * @param item The workspace item to go back
     * @return true if successfully went back, false otherwise
     */
    boolean goToPreviousStep(Object item);
}