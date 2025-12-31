# Design Document: DSpace Angular to Vaadin Migration

## Overview

This design outlines the migration of DSpace's Angular-based user interface to a Vaadin full-stack Java application. The solution integrates directly with the DSpace backend services while maintaining modularity and coexisting with the existing Angular UI. The Vaadin UI will be deployed as a separate module within the DSpace backend, accessible via the "/vaadin" route path.

The migration leverages Vaadin's server-side rendering and component-based architecture to create a maintainable, type-safe interface that directly accesses DSpace's Java services without the overhead of REST API serialization.

## Architecture

### High-Level Architecture

```mermaid
graph TB
    subgraph "DSpace Backend"
        subgraph "Web Layer"
            AR[Angular Routes /]
            VR[Vaadin Routes /vaadin]
            RM[Route Manager]
        end
        
        subgraph "Vaadin UI Module"
            VV[Vaadin Views]
            VC[Vaadin Components]
            VS[Vaadin Services]
        end
        
        subgraph "Core DSpace Services"
            CS[Content Service]
            AS[Authentication Service]
            MS[Metadata Service]
            SS[Search Service]
        end
        
        subgraph "Data Layer"
            DB[(Database)]
            FS[File Storage]
        end
    end
    
    subgraph "Client Browser"
        AU[Angular UI]
        VU[Vaadin UI]
    end
    
    AU --> AR
    VU --> VR
    RM --> AR
    RM --> VR
    VR --> VV
    VV --> VC
    VC --> VS
    VS --> CS
    VS --> AS
    VS --> MS
    VS --> SS
    CS --> DB
    CS --> FS
```

### Module Integration Strategy

The Vaadin UI module will be integrated as a separate Maven module within the DSpace project structure:

- **dspace-vaadin-ui**: New Maven module containing all Vaadin components and views
- **dspace-server**: Modified to include routing configuration for Vaadin paths
- **dspace-api**: Shared dependency providing access to core DSpace services

### Routing Strategy

- Angular UI: All existing routes (/, /browse, /search, /submit, etc.)
- Vaadin UI: Parallel routes under /vaadin prefix (/vaadin, /vaadin/browse, /vaadin/search, /vaadin/submit)
- Route resolution handled at the web server level with fallback mechanisms

## Components and Interfaces

### Core Vaadin Components

#### 1. MainLayout
- **Purpose**: Primary application layout with navigation and header
- **Responsibilities**: User authentication display, main navigation menu, responsive layout
- **Integration**: Direct access to DSpace AuthenticationService

#### 2. BrowseView
- **Purpose**: Browse collections and communities
- **Responsibilities**: Hierarchical display of repository structure, pagination, filtering
- **Integration**: Direct access to DSpace BrowseService and CommunityService

#### 3. SearchView
- **Purpose**: Search interface and results display
- **Responsibilities**: Search form, faceted search, result pagination, sorting
- **Integration**: Direct access to DSpace DiscoveryService

#### 4. ItemView
- **Purpose**: Display individual items with metadata and files
- **Responsibilities**: Metadata rendering, file download links, citation display
- **Integration**: Direct access to DSpace ItemService and BitstreamService

#### 5. SubmissionView
- **Purpose**: Multi-step item submission workflow
- **Responsibilities**: Form validation, file upload, metadata entry, workflow progression
- **Integration**: Direct access to DSpace SubmissionService and WorkflowService

#### 6. MetadataEditor
- **Purpose**: Reusable metadata editing component
- **Responsibilities**: Dynamic form generation, validation, schema support
- **Integration**: Direct access to DSpace MetadataService

### Service Layer Interfaces

#### VaadinAuthenticationService
```java
public interface VaadinAuthenticationService {
    Optional<EPerson> getCurrentUser();
    boolean authenticate(String username, String password);
    void logout();
    boolean hasPermission(DSpaceObject object, int action);
}
```

#### VaadinContentService
```java
public interface VaadinContentService {
    List<Community> getTopLevelCommunities();
    List<Collection> getCollections(Community community);
    List<Item> getItems(Collection collection, int offset, int limit);
    Optional<Item> getItem(UUID id);
    SearchResults search(String query, List<String> filters, int offset, int limit);
}
```

#### VaadinSubmissionService
```java
public interface VaadinSubmissionService {
    WorkspaceItem createWorkspaceItem(Collection collection, EPerson submitter);
    void updateMetadata(WorkspaceItem item, List<MetadataValue> metadata);
    void addBitstream(WorkspaceItem item, InputStream content, String filename);
    WorkflowItem submitForReview(WorkspaceItem item);
}
```

## Data Models

### Vaadin-Specific Data Transfer Objects

#### ItemDTO
```java
public class ItemDTO {
    private UUID id;
    private String handle;
    private Map<String, List<String>> metadata;
    private List<BitstreamDTO> bitstreams;
    private Date lastModified;
    private boolean archived;
    
    // Constructors, getters, setters
}
```

#### SearchResultDTO
```java
public class SearchResultDTO {
    private List<ItemDTO> items;
    private long totalResults;
    private Map<String, List<FacetValue>> facets;
    private int currentPage;
    private int pageSize;
    
    // Constructors, getters, setters
}
```

#### MetadataFieldDTO
```java
public class MetadataFieldDTO {
    private String schema;
    private String element;
    private String qualifier;
    private String label;
    private boolean required;
    private boolean repeatable;
    private String inputType;
    
    // Constructors, getters, setters
}
```

### Data Conversion Layer

A conversion layer will transform DSpace domain objects to Vaadin DTOs:

```java
@Component
public class DSpaceToVaadinConverter {
    public ItemDTO convertItem(Item item);
    public CommunityDTO convertCommunity(Community community);
    public CollectionDTO convertCollection(Collection collection);
    public SearchResultDTO convertSearchResults(DiscoverResult result);
}
```

## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system-essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

### Property Reflection

After analyzing all acceptance criteria, several properties can be consolidated to eliminate redundancy:

- Properties about UI equivalence (display, navigation, workflows) can be combined into comprehensive equivalence properties
- Authentication and authorization properties can be consolidated into security equivalence properties  
- Data access and persistence properties can be unified into data integrity properties
- Error handling properties can be combined into comprehensive error management properties

### Core Properties

**Property 1: UI Feature Equivalence**
*For any* feature available in the Angular UI, the Vaadin UI should provide equivalent functionality accessible through corresponding routes and user interactions
**Validates: Requirements 1.1, 1.3, 2.1, 2.2, 2.3, 2.4, 2.5**

**Property 2: Business Logic Consistency**
*For any* administrative or user operation, performing the same action through either UI should produce identical results in the backend system
**Validates: Requirements 1.2, 3.1, 3.4, 7.2**

**Property 3: Data Display Equivalence**
*For any* item or collection, the metadata, relationships, and content displayed should be identical between the Angular and Vaadin UIs
**Validates: Requirements 1.5, 2.3, 2.4**

**Property 4: Authentication and Authorization Equivalence**
*For any* user and permission scenario, the authentication process and access controls should behave identically in both UIs
**Validates: Requirements 4.1, 4.2, 4.3, 4.4, 4.5**

**Property 5: Direct Service Integration**
*For any* data operation, the Vaadin UI should access DSpace services directly through Java interfaces without HTTP serialization
**Validates: Requirements 5.1, 5.3**

**Property 6: Submission Workflow Equivalence**
*For any* submission process, the steps, validation rules, and outcomes should be identical between both UIs
**Validates: Requirements 3.1, 3.2, 3.3, 3.5**

**Property 7: Error Handling Consistency**
*For any* error condition, the Vaadin UI should display equivalent error messages and provide the same recovery options as the Angular UI
**Validates: Requirements 6.1, 6.4**

**Property 8: System Stability Under Failure**
*For any* critical error or service failure, the system should maintain data integrity and application stability
**Validates: Requirements 6.2, 6.3, 6.5**

**Property 9: Route Coexistence**
*For any* request path, the system should correctly route "/vaadin" paths to the Vaadin UI while preserving all existing Angular routes
**Validates: Requirements 5.2, 5.5**

**Property 10: Data Integrity Preservation**
*For any* CRUD operation performed through the Vaadin UI, the data should be persisted correctly and maintain referential integrity
**Validates: Requirements 7.1, 7.3, 7.5**

## Error Handling

### Error Categories and Strategies

#### 1. Authentication Errors
- **Invalid Credentials**: Display user-friendly login error messages
- **Session Timeout**: Redirect to login with session expiry notification
- **Permission Denied**: Show access denied page with contact information

#### 2. Data Access Errors
- **Item Not Found**: Display 404 page with search suggestions
- **Database Connection Issues**: Show maintenance page with retry option
- **Service Unavailable**: Graceful degradation with cached data when possible

#### 3. Validation Errors
- **Form Validation**: Highlight invalid fields with specific error messages
- **File Upload Errors**: Display file-specific error messages (size, type, corruption)
- **Metadata Validation**: Show field-level validation errors with correction hints

#### 4. System Errors
- **Unexpected Exceptions**: Log detailed error information, show generic user message
- **Memory Issues**: Implement circuit breakers and resource monitoring
- **Configuration Errors**: Fail fast with clear administrator guidance

### Error Recovery Mechanisms

```java
@Component
public class VaadinErrorHandler implements ErrorHandler {
    
    public void handleError(ErrorEvent event) {
        Throwable throwable = event.getThrowable();
        
        if (throwable instanceof AuthenticationException) {
            redirectToLogin();
        } else if (throwable instanceof ValidationException) {
            displayValidationErrors(throwable);
        } else if (throwable instanceof DataAccessException) {
            showDataErrorDialog();
        } else {
            logError(throwable);
            showGenericErrorMessage();
        }
    }
}
```

## Testing Strategy

### Dual Testing Approach

The migration requires both unit testing and property-based testing to ensure comprehensive coverage:

- **Unit tests** verify specific examples, edge cases, and integration points
- **Property tests** verify universal properties across all inputs and scenarios
- Together they provide complete coverage: unit tests catch concrete bugs, property tests verify general correctness

### Unit Testing Requirements

Unit tests will focus on:
- Component rendering and user interaction handling
- Service integration points and data conversion
- Specific workflow scenarios and edge cases
- Error handling for known failure modes

### Property-Based Testing Requirements

Property-based testing will use **QuickCheck for Java (junit-quickcheck)** as the testing library. Each property-based test will:
- Run a minimum of 100 iterations to ensure thorough coverage
- Be tagged with comments referencing the design document properties
- Use the format: `**Feature: dspace-vaadin-migration, Property {number}: {property_text}**`
- Generate random test data appropriate to the domain (users, items, collections, metadata)

Example property test structure:
```java
@Property
public void testUIFeatureEquivalence(@ForAll ItemGenerator item) {
    // **Feature: dspace-vaadin-migration, Property 1: UI Feature Equivalence**
    // Test that both UIs display the same information for any item
    VaadinItemView vaadinView = new VaadinItemView(item);
    AngularItemData angularData = angularService.getItemData(item.getId());
    
    assertThat(vaadinView.getDisplayedMetadata())
        .isEqualTo(angularData.getMetadata());
}
```

### Integration Testing

Integration tests will verify:
- End-to-end workflows produce identical results
- Database operations maintain data integrity
- Authentication and authorization work correctly
- Route handling separates UIs properly

### Performance Testing

Performance tests will compare:
- Page load times between Angular and Vaadin UIs
- Memory usage during typical operations
- Response times for search and browse operations
- Concurrent user handling capabilities

### Test Data Management

Test data will include:
- Sample communities, collections, and items
- Various metadata schemas and field types
- Different user roles and permission scenarios
- Edge cases like empty collections and malformed metadata

## Implementation Phases

### Phase 1: Foundation (Weeks 1-2)
- Set up Vaadin module structure within DSpace
- Configure routing for /vaadin paths
- Implement basic authentication integration
- Create main layout and navigation structure

### Phase 2: Core Views (Weeks 3-6)
- Implement browse functionality
- Create search interface and results display
- Build item detail views
- Add basic error handling

### Phase 3: Content Management (Weeks 7-10)
- Implement submission workflows
- Create metadata editing components
- Add file upload functionality
- Build administrative interfaces

### Phase 4: Testing and Refinement (Weeks 11-12)
- Comprehensive testing suite implementation
- Performance optimization
- UI/UX refinement
- Documentation completion

### Deployment Strategy

1. **Development Environment**: Deploy alongside existing Angular UI for comparison testing
2. **Staging Environment**: Full feature testing with production-like data
3. **Production Rollout**: Gradual rollout with feature flags, maintaining Angular UI as fallback
4. **Migration Period**: Both UIs available during transition period
5. **Full Migration**: Angular UI deprecation after successful Vaadin adoption