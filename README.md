# Full-Stack QR Code Generator

A full-stack web application for generating and downloading customizable QR codes from text and URLs using Java, Spring Boot and ZXing.

## Features

- Generate QR codes from text and URLs
- Customize QR code width and height
- Preview generated QR codes
- Download QR codes in PNG format
- Responsive user interface
- Frontend and backend input validation
- Centralized exception handling
- Swagger API documentation
- JUnit and Mockito unit testing

## Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | HTML5, CSS3, JavaScript |
| Backend | Java 17, Spring Boot |
| QR Generation | ZXing |
| API Documentation | Swagger, OpenAPI |
| Testing | JUnit, Mockito, Postman |
| Build Tool | Maven |
| Version Control | Git, GitHub |

## Application Architecture

Browser → JavaScript Fetch API → REST Controller → Service Layer → ZXing → PNG Response

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /hello | Returns welcome message |
| GET | /generate | Generates QR code |
| GET | /download | Downloads QR code |

## Request Parameters

| Parameter | Type | Description |
|---|---|---|
| text | String | Text or URL to encode |
| width | Integer | Image width, default 300 |
| height | Integer | Image height, default 300 |

Supported dimension inputs: 100–1000 pixels.

## Prerequisites

- Java 17 or later, compatible with the Spring Boot version
- Git
- IntelliJ IDEA or another Java IDE

## Running the Application

Clone the repository and navigate to the project directory.

On Windows:

```bash
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

Open the application:

http://localhost:8080/

## Swagger API Documentation

http://localhost:8080/swagger-ui/index.html

## Running Tests

```bash
.\mvnw.cmd clean test
```

## Building the Application

```bash
.\mvnw.cmd clean package
```

## Screenshots

### Application Homepage

![Homepage](screenshots/homepage.png)

### QR Code Generation

![QR Generation](screenshots/qr-generation.png)

### Swagger API Documentation

![Swagger](screenshots/swagger.png)

### Unit Testing

![JUnit Tests](screenshots/junit-tests.png)

## Future Enhancements

- Custom QR code colors
- Logo integration
- QR code generation history
- Docker containerization
- Cloud deployment

## Learning Outcomes

- REST API development
- Layered architecture
- Dependency injection
- Exception handling
- Frontend-backend integration
- Asynchronous JavaScript programming
- Automated unit testing
- API documentation
- Maven build management