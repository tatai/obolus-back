# Obolus Back

Obolus Back is a Spring Boot application that serves as the backend for the Obolus personal finance management tool. It provides a REST API for managing financial data, including transactions, accounts, and categories.

## Main Features

*   **REST API:** A comprehensive API for managing personal finance data.
*   **3-Layer Architecture:** A strict, well-defined architecture that separates concerns into `application`, `domain`, and `infrastructure` layers.
*   **Spring Boot:** Built on the robust and widely-used Spring Boot framework.
*   **JPA & Hibernate:** Utilizes JPA and Hibernate for database persistence.
*   **PostgreSQL:** Uses PostgreSQL as its database.
*   **Flyway:** Manages database migrations with Flyway.
*   **Retrofit & OkHttp:** Handles external API communication.
*   **Lombok:** Reduces boilerplate code with Lombok.
*   **JUnit & Mockito:** A comprehensive testing suite using JUnit 5 and Mockito.

## Getting Started

### Prerequisites

*   Java 21
*   Maven
*   PostgreSQL

### Building the Project

To build the project, run the following command:

```bash
mvn package -DskipTests
```

### Running Tests

To run the unit tests, use the following command:

```bash
mvn test
```

### Running the Application

The application requires the following environment variables to be set:

| Variable                  | Required | Description                                                              | Default Value                                             |
| ------------------------- | -------- | ------------------------------------------------------------------------ | --------------------------------------------------------- |
| `DATABASE_PASSWORD`       | Yes      | DB password                                                              |                                                           |
| `DATABASE_URL`            | Yes      | PostgreSQL JDBC URL                                                      |                                                           |
| `DATABASE_USERNAME`       | Yes      | DB username                                                              |                                                           |
| `KEYCLOAK_PERMISSIONS_URL`| Yes      | URL of the Keycloak permissions endpoint for opaque token introspection |                                                           |
| `PORT`                    | No       | HTTP port                                                                | `8080`                                                    |
| `PREDICTION_API_HOST`     | No       | Base URL of the prediction service                                       | `http://transaction-service.accounting.localtest.me:8500` |

Once the environment variables are set, you can run the application with the following command:

```bash
java -jar target/back-1.0.0.jar
```

### Building a Docker Image

You can easily create a Docker image for the application using Cloud Native Buildpacks. Run the following command:

```bash
mvn -Dspring-boot.build-image.imageName=${NAME}:${VERSION} clean package pring-boot:build-image
```

This will generate a Docker image with the name of the artifact and the version as the tag.

## Architecture

The project follows a strict 3-layer architecture:

*   **`application/`**: Contains controllers, DTOs, converters, validations, exception handlers, and bean configuration.
*   **`domain/`**: Contains models (records), repository interfaces, service interfaces, use cases, and domain exceptions.
*   **`infrastructure/`**: Contains repository implementations, service implementations, JPA entities, and external API clients.

The dependency rules are enforced at test time by ArchUnit:

*   `application` can access everything.
*   `infrastructure` can only be accessed by `application` and `infrastructure`.
*   `domain` cannot depend on `application` or `infrastructure`.
