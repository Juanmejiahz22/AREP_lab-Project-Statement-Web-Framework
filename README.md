# Simple Web Framework

A lightweight Java web framework for building REST services and serving static files. The framework provides a simple API for defining routes using lambda functions and serving static content.

## Description

This project implements a basic web server from scratch using Java ServerSocket. It allows developers to define REST endpoints using lambda expressions and serve static files (HTML, CSS, JavaScript, images) without requiring external web server dependencies.

## Architecture

### Components

**WebFramework** - Main class providing static methods:
- `get(path, handler)` - Define GET routes with lambda handlers
- `staticfiles(location)` - Configure static files location
- `start()` - Start the HTTP server

**Request** - Encapsulates HTTP request information:
- Parse HTTP headers and request line
- Extract query parameters
- `getValues(name)` - Get query parameter values

**Response** - Handles HTTP responses:
- Set status codes and content types
- Write text or binary content

**RouteHandler** - Functional interface for route handlers

### Request Flow

```
Client (Browser)
    |
    | HTTP Request: GET /App/hello?name=John
    v
WebFramework (Server)
    |
    | Parse request, extract parameters
    | Match route
    v
Handler (Lambda)
    |
    | Execute: (req, res) -> "Hello " + req.getValues("name")
    v
Response: "Hello John"
    |
    v
Client receives response
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Git

## Installation and Execution

Clone the repository:
```bash
git clone https://github.com/Juanmejiahz22/AREP_lab-Project-Statement-Web-Framework.git
cd AREP_lab-Project-Statement-Web-Framework
```

Compile the project:
```bash
mvn clean compile
```

Run the example application:
```bash
mvn exec:java
```

The server will start on http://localhost:8080

## Usage

Basic example:

```java
import static edu.escuelaing.arep.framework.WebFramework.*;

public class MyApp {
    public static void main(String[] args) {
        staticfiles("/webroot");
        
        get("/App/hello", (req, resp) -> "Hello " + req.getValues("name"));
        
        get("/App/pi", (req, resp) -> String.valueOf(Math.PI));
        
        start();
    }
}
```

## Available Endpoints

The example application provides the following endpoints:

REST Services:
- GET /App/hello?name=Pedro - Returns: Hello Pedro
- GET /App/pi - Returns: 3.141592653589793
- GET /App/sin?degrees=90 - Returns sine of 90 degrees
- GET /App/cos?degrees=0 - Returns cosine of 0 degrees

Static Files:
- GET /index.html - Demo page

## Testing

Run unit tests:
```bash
mvn test
```

Test output:
```
[INFO] Running edu.escuelaing.arep.framework.RequestTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] Results:
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

Manual testing with curl:

```bash
curl "http://localhost:8080/App/hello?name=Pedro"
# Output: Hello Pedro

curl "http://localhost:8080/App/pi"
# Output: 3.141592653589793

curl "http://localhost:8080/App/sin?degrees=90"
# Output: 1.0

curl "http://localhost:8080/App/cos?degrees=0"
# Output: 1.0
```

Browser testing:
Open http://localhost:8080/index.html for an interactive demo.

## Test Evidence

### Unit Tests Execution

Screenshot showing the execution of all unit tests with Maven:

![Unit Tests](images/tests.png)

### Server Execution

Screenshot showing the server starting and displaying registered routes:

![Server Start](images/server-start.png)

### REST Service Tests

Screenshot showing REST service responses in browser or Postman:

![REST Tests](images/rest-tests.png)

Example requests tested:
- http://localhost:8080/App/hello?name=Pedro
- http://localhost:8080/App/pi
- http://localhost:8080/App/sin?degrees=90
- http://localhost:8080/App/cos?degrees=0

### Static Files Test

Screenshot showing the demo page loaded in browser:

![Demo Page](images/demo-page.png)

### Curl Tests

Screenshot showing curl command tests in terminal:

![Curl Tests](images/curl-tests.png)

## Project Structure

```
src/
├── main/
│   ├── java/edu/escuelaing/arep/
│   │   ├── framework/
│   │   │   ├── WebFramework.java
│   │   │   ├── Request.java
│   │   │   ├── Response.java
│   │   │   └── RouteHandler.java
│   │   └── app/
│   │       └── ExampleApp.java
│   └── resources/webroot/
│       ├── index.html
│       ├── styles.css
│       └── app.js
└── test/java/edu/escuelaing/arep/framework/
    └── RequestTest.java
```

## Technical Implementation

### HTTP Server
The framework implements a basic HTTP/1.1 server using Java's ServerSocket class. It listens on port 8080 and handles incoming TCP connections.

### Request Processing
1. Accept client connection
2. Parse HTTP request line and headers
3. Extract path and query parameters
4. Match route or find static file
5. Execute handler or serve file
6. Send HTTP response

### Routing
Routes are stored in a ConcurrentHashMap mapping paths to RouteHandler lambda functions. When a request arrives, the framework checks if the path exists in the routes map and executes the corresponding handler.

### Static Files
If no route matches, the framework searches for static files in the configured location. It automatically determines the content type based on file extension.

## Build Commands

Compile:
```bash
mvn clean compile
```

Run tests:
```bash
mvn test
```

Package:
```bash
mvn package
```

Execute:
```bash
mvn exec:java
```

## License

Educational project for AREP course at Escuela Colombiana de Ingeniería Julio Garavito.
