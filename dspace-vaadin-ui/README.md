# DSpace Vaadin UI Module

This module provides a Vaadin-based user interface for DSpace digital repository platform.

## Overview

The DSpace Vaadin UI module is designed to replace the existing Angular-based frontend with a full-stack Java application using Vaadin framework. This module integrates directly with DSpace backend services without requiring REST API serialization.

## Features

- Server-side rendering with Vaadin components
- Direct integration with DSpace Java services
- Coexistence with existing Angular UI via /vaadin routing
- Property-based testing for correctness validation
- Spring Boot integration for dependency injection

## Project Structure

```
dspace-vaadin-ui/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/dspace/vaadin/
│   │   │       ├── config/           # Configuration classes
│   │   │       ├── service/          # Service interfaces and implementations
│   │   │       └── DSpaceVaadinApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/                     # Unit and property-based tests
│       └── resources/                # Test resources
└── pom.xml
```

## Building

To build the project:

```bash
mvn clean compile
```

To run in development mode:

```bash
mvn spring-boot:run
```

To build for production:

```bash
mvn clean package -Pproduction
```

## Configuration

The application can be configured through `application.properties`:

- `server.servlet.context-path=/vaadin` - Sets the context path for Vaadin UI
- `vaadin.productionMode=false` - Development mode setting
- `dspace.dir` - DSpace installation directory

## Testing

The project includes both unit tests and property-based tests using junit-quickcheck:

```bash
mvn test
```

## Integration with DSpace

This module is designed to be deployed as part of the DSpace backend while maintaining clear module boundaries. The routing configuration ensures that:

- `/vaadin/*` paths are handled by this Vaadin application
- All other paths continue to work with the existing Angular UI
- Direct Java service integration eliminates REST API overhead

## Development Status

This is the initial project structure setup. Service implementations currently contain placeholder code that will be replaced with actual DSpace service integration as development progresses.