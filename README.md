# 🧮 REST Calculator with Frontend

A full-stack calculator application built with a **JAX-RS REST API backend** (Java + Jersey + Tomcat) and a **React + Vite frontend** (styled with Tailwind CSS). The frontend communicates with the backend via HTTP fetch requests to perform basic arithmetic operations.

---

## 📁 Project Structure

```
REST Calculator with Frontend/
├── backend/                  # Java JAX-RS REST API (Maven project)
│   ├── pom.xml               # Maven build configuration
│   └── src/
│       └── main/
│           ├── java/com/amith/calculator/
│           │   ├── config/
│           │   │   ├── AppConfig.java       # JAX-RS application entry point
│           │   │   └── CORSFilter.java      # CORS configuration filter
│           │   ├── model/
│           │   │   └── CalculatorModel.java # Business logic (arithmetic)
│           │   └── resource/
│           │       └── CalculatorResource.java # REST endpoints
│           └── webapp/
│               └── WEB-INF/
│                   └── web.xml             # Servlet configuration for Tomcat
│
└── frontend/                 # React + Vite app
    ├── index.html            # HTML entry point
    ├── package.json          # Node.js dependencies & scripts
    ├── vite.config.js        # Vite + Tailwind plugin configuration
    └── src/
        ├── main.jsx          # React app bootstrap
        ├── App.jsx           # Main calculator UI component
        ├── App.css           # Component-level styles
        └── index.css         # Global styles
```

---

## 🔧 Technologies Used

| Layer     | Technology                        |
|-----------|-----------------------------------|
| Backend   | Java 17, JAX-RS, Jersey 3.1.6     |
| Server    | Apache Tomcat 10+                 |
| Build     | Maven                             |
| Frontend  | React 19, Vite 7, Tailwind CSS 4  |
| API Style | REST (HTTP GET with query params) |

---

## 🗂️ Backend (`/backend`)

The backend is a **Maven WAR project** that exposes a RESTful calculator API using **JAX-RS** (Jakarta EE standard) implemented by the **Jersey** framework, deployed on **Apache Tomcat**.

### Why JAX-RS?
JAX-RS (Jakarta RESTful Web Services) is the standard Java API for building REST web services. It uses simple annotations like `@GET`, `@Path`, and `@QueryParam` to map HTTP requests to Java methods — no boilerplate servlet code required.

### Why Tomcat?
Apache Tomcat is a lightweight, open-source servlet container that serves as the runtime environment for the WAR file. When the project is built with Maven (`mvn package`), it produces a `.war` file that is deployed directly into Tomcat's `webapps/` directory.

---

### 📄 Backend File Descriptions

#### `pom.xml`
The **Maven Project Object Model** file. It defines the project coordinates (`groupId`, `artifactId`, `version`), declares all dependencies, and configures the build output as a `.war` file.

Key dependencies included:
- `jersey-server` — Core Jersey JAX-RS implementation
- `jersey-container-servlet` — Integrates Jersey with the Tomcat servlet container
- `jersey-hk2` — Dependency injection framework used internally by Jersey
- `jakarta.servlet-api` — The Servlet API (marked as `provided` because Tomcat supplies it at runtime)

---

#### `AppConfig.java`
**Path:** `src/main/java/com/amith/calculator/config/AppConfig.java`

The **JAX-RS Application configuration class**. It extends Jersey's `ResourceConfig` and is annotated with `@ApplicationPath("/api")`, which sets the base URL prefix for all REST endpoints.

In its constructor, it:
- Scans the `com.amith.calculator` package to auto-discover all resources and providers
- Explicitly registers the `CORSFilter` to ensure cross-origin requests are handled

```
Base URL: http://localhost:8080/jaxrs-calculator/api/
```

---

#### `CORSFilter.java`
**Path:** `src/main/java/com/amith/calculator/config/CORSFilter.java`

A **JAX-RS response filter** (`ContainerResponseFilter`) that adds CORS (Cross-Origin Resource Sharing) headers to every HTTP response.

This is essential because the browser frontend (running on `http://localhost:5173`) makes requests to the backend (running on `http://localhost:8080`), which are blocked by the browser's same-origin policy. The filter adds:
- `Access-Control-Allow-Origin: http://localhost:5173`
- `Access-Control-Allow-Headers: origin, content-type, accept, authorization`
- `Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS`

---

#### `CalculatorModel.java`
**Path:** `src/main/java/com/amith/calculator/model/CalculatorModel.java`

The **business logic / model layer** of the application. This plain Java class performs the actual arithmetic calculations. It follows the **MVC pattern** — keeping data logic separate from the REST layer.

| Method        | Description                                        |
|---------------|----------------------------------------------------|
| `add(a, b)`   | Returns `a + b`                                    |
| `sub(a, b)`   | Returns `a - b`                                    |
| `mul(a, b)`   | Returns `a * b`                                    |
| `div(a, b)`   | Returns `a / b` (throws `ArithmeticException` if `b == 0`) |

---

#### `CalculatorResource.java`
**Path:** `src/main/java/com/amith/calculator/resource/CalculatorResource.java`

The **REST controller (resource)** class. It is annotated with `@Path("/calculator")` and exposes four GET endpoints. Each method delegates the actual calculation to `CalculatorModel`.

| Endpoint                        | Operation      | Example                                      |
|---------------------------------|----------------|----------------------------------------------|
| `GET /api/calculator/add?a=&b=` | Addition       | `/api/calculator/add?a=10&b=5` → `15.0`     |
| `GET /api/calculator/sub?a=&b=` | Subtraction    | `/api/calculator/sub?a=10&b=5` → `5.0`      |
| `GET /api/calculator/mul?a=&b=` | Multiplication | `/api/calculator/mul?a=10&b=5` → `50.0`     |
| `GET /api/calculator/div?a=&b=` | Division       | `/api/calculator/div?a=10&b=5` → `2.0`      |

---

#### `web.xml`
**Path:** `src/main/webapp/WEB-INF/web.xml`

The **Servlet deployment descriptor** for Tomcat. It registers the Jersey `ServletContainer` as the servlet engine and maps all requests matching `/api/*` to it. It also configures package scanning so Jersey can discover the REST resources automatically.

---

## 🖥️ Frontend (`/frontend`)

The frontend is a **React single-page application** built with **Vite** as the bundler and **Tailwind CSS** for utility-first styling. It provides a simple UI where users enter two numbers and click an operation button to get the result from the backend API.

---

### 📄 Frontend File Descriptions

#### `index.html`
The single HTML page that serves as the application shell. It contains a `<div id="root">` where React mounts the entire application, and loads `main.jsx` as the ES module entry point.

---

#### `package.json`
The **Node.js project manifest**. It lists all dependencies and defines the npm scripts:

| Script          | Command        | Purpose                            |
|-----------------|----------------|------------------------------------|
| `npm run dev`   | `vite`         | Starts the dev server on port 5173 |
| `npm run build` | `vite build`   | Bundles the app for production     |
| `npm run lint`  | `eslint .`     | Runs code quality checks           |
| `npm run preview` | `vite preview` | Previews the production build    |

Key dependencies:
- `react` & `react-dom` — The React library
- `tailwindcss` & `@tailwindcss/vite` — Tailwind CSS with Vite plugin integration
- `vite` & `@vitejs/plugin-react` — Dev server and React transformation

---

#### `vite.config.js`
The **Vite build tool configuration** file. It registers two Vite plugins:
1. `@vitejs/plugin-react` — Enables JSX transformation and React Fast Refresh for hot module reloading
2. `@tailwindcss/vite` — Integrates Tailwind CSS v4 directly into the Vite build pipeline

---

#### `src/main.jsx`
The **React application bootstrap** file. It uses `createRoot` from `react-dom/client` to mount the `<App />` component into the `#root` div in `index.html`. The app is wrapped in `<StrictMode>` to highlight potential issues during development.

---

#### `src/App.jsx`
The **main and only React component** — the entire calculator UI lives here. It uses React's `useState` hook to manage:
- `a`, `b` — The two numeric inputs
- `result` — The result returned from the API
- `error` — Any validation or network error message

The `callApi(operation)` function is an `async` function that:
1. Validates that both inputs are filled
2. Calls the backend REST endpoint using the browser's `fetch` API
3. Parses the JSON response and updates the `result` state
4. Catches and displays any network/server errors

The UI renders two number inputs and four colored buttons (Add, Sub, Mul, Div), each triggering the corresponding API call.

---

#### `src/index.css`
**Global stylesheet** imported in `main.jsx`. Used for base-level CSS resets or global style rules.

---

#### `src/App.css`
**Component-level stylesheet** for `App.jsx`. Can be used for any custom styles not covered by Tailwind utility classes.

---

## 🚀 Getting Started

### Prerequisites
- **Java 17+**
- **Maven 3.6+**
- **Apache Tomcat 10+**
- **Node.js 18+** and **npm**

---

### ▶️ Running the Backend

1. Navigate to the backend folder:
   ```bash
   cd backend
   ```

2. Build the WAR file with Maven:
   ```bash
   mvn clean package
   ```

3. Copy the generated WAR to Tomcat's webapps directory:
   ```
   target/jaxrs-calculator.war  →  <TOMCAT_HOME>/webapps/
   ```

4. Start Tomcat:
   ```bash
   <TOMCAT_HOME>/bin/startup.bat   # Windows
   <TOMCAT_HOME>/bin/startup.sh    # Linux/Mac
   ```

5. The API will be available at:
   ```
   http://localhost:8080/jaxrs-calculator/api/calculator/
   ```

**Test with a browser or curl:**
```bash
curl "http://localhost:8080/jaxrs-calculator/api/calculator/add?a=10&b=5"
# Response: 15.0
```

---

### ▶️ Running the Frontend

1. Navigate to the frontend folder:
   ```bash
   cd frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm run dev
   ```

4. Open your browser at:
   ```
   http://localhost:5173
   ```

> ⚠️ **Important:** Make sure the backend is running before using the frontend, as the UI sends requests to `http://localhost:8080`.

---

## 🌐 How It Works

```
[User clicks Add in Browser]
        ↓
[App.jsx calls fetch()]
        ↓
[GET http://localhost:8080/jaxrs-calculator/api/calculator/add?a=10&b=5]
        ↓
[CORSFilter adds Access-Control headers]
        ↓
[CalculatorResource.add() is invoked]
        ↓
[CalculatorModel.add(10, 5) → 15.0]
        ↓
[Response "15.0" returned to browser]
        ↓
[React updates UI: "Result: 15.0"]
```

---

## 📝 License

This project is created for educational purposes to demonstrate full-stack development using JAX-RS REST APIs with a modern React frontend.
