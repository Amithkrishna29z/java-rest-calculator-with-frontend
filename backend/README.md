# JAX-RS REST Calculator

This project is a simple RESTful Calculator application built using **JAX-RS (Jersey)** and **Jakarta Servlet**, designed to run on a **Tomcat** server.

## Project Structure & File Relevance

- **`src/main/java/com/amith/calculator/config/AppConfig.java`**:
  - The configuration entry point for the JAX-RS application.
  - Extends `jakarta.ws.rs.core.Application`.
  - Defines the base application path (e.g., `/api`).

- **`src/main/java/com/amith/calculator/model/CalculatorModel.java`**:
  - Contains the core business logic.
  - Performs the actual arithmetic calculations (add, subtract, multiply, divide).
  - Pure Java class, no dependencies on web libraries.

- **`src/main/java/com/amith/calculator/resource/CalculatorResource.java`**:
  - The REST Controller (Resource) class.
  - Handles incoming HTTP requests and maps them to methods.
  - Delegates logic to `CalculatorModel`.
  - Uses annotations like `@Path`, `@GET`, `@QueryParam`, and `@Produces`.

- **`src/main/webapp/WEB-INF/web.xml`**:
  - Validates and configures the Servlet container (Tomcat).
  - Maps the Jersey Servlet container to handle requests matching the URL pattern `/api/*`.

- **`pom.xml`**:
  - Maven configuration file.
  - Manages dependencies like `jersey-server`, `jersey-container-servlet`, and `jakarta.servlet-api`.

## Technology Stack

### JAX-RS (Jakarta RESTful Web Services)
JAX-RS is the Java API specification for creating RESTful web services.
- **Purpose**: It provides annotations (like `@Path`, `@GET`, `@POST`) to simplify the development of REST APIs.
- **Jersey**: This project uses **Eclipse Jersey**, which is the reference implementation of JAX-RS.

### Apache Tomcat
Tomcat is an open-source web server and Servlet container.
- **Purpose**: It provides the runtime environment to host and execute this Java Web Application (WAR). It handles the low-level communication (HTTP) and passes requests to the JAX-RS Servlet.

## Build and Run Instructions

### Prerequisites
- **Java JDK 17+**
- **Apache Maven**
- **Apache Tomcat 10+** (since we are using Jakarta EE 6)

### Step 1: Build the Project
Open a terminal in the project root directory and run:

```sh
mvn clean package
```

This will generate a `.war` file (e.g., `jaxrs-calculator.war`) in the `target/` directory.

### Step 2: Deploy to Tomcat
1. Copy the generated `jaxrs-calculator.war` file from the `target/` directory.
2. Paste it into the `webapps/` folder of your Tomcat installation.
3. Start the Tomcat server (run `bin/startup.bat` on Windows or `bin/startup.sh` on Linux/Mac).

Tomcat will automatically deploy the WAR file.

## Testing the API

Once deployed, you can test the calculator using a web browser or a tool like Postman or curl.

**Base URL**: `http://localhost:8080/jaxrs-calculator/api`

### Example Endpoints

| Operation | Method | URL Example | Result |
|-----------|--------|-------------|--------|
| **Add** | GET | `http://localhost:8080/jaxrs-calculator/api/calculator/add?a=10&b=5` | `15.0` |
| **Subtract** | GET | `http://localhost:8080/jaxrs-calculator/api/calculator/sub?a=10&b=5` | `5.0` |
| **Multiply** | GET | `http://localhost:8080/jaxrs-calculator/api/calculator/mul?a=10&b=5` | `50.0` |
| **Divide** | GET | `http://localhost:8080/jaxrs-calculator/api/calculator/div?a=10&b=5` | `2.0` |

### Try it now (Browser)
Click this link to test addition:
[http://localhost:8080/jaxrs-calculator/api/calculator/add?a=100&b=20](http://localhost:8080/jaxrs-calculator/api/calculator/add?a=100&b=20)
