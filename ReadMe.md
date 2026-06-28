🏭 AI-Powered Real-Time Predictive Maintenance Platform
An enterprise-ready, full-stack predictive analytics ecosystem that solves a classic Industrial Internet of Things (IoT) challenge: predicting manufacturing equipment failures before they happen.

This system integrates a high-throughput Java Spring Boot microservice for data orchestration and relational persistence, a Python FastAPI deep inference engine executing a Random Forest Classifier, and a real-time frontend dashboard to visualize live asset telemetry.

🏗️ System Architecture
The platform uses a decoupled, event-driven microservices architecture designed to process high-frequency telemetry streams without blocking backend performance:


[ IoT Sensor Simulator ] 
         │  (HTTP POST / Raw Telemetry JSON)
         ▼
[ Java Spring Boot Backend Gateway ] ──(Persist Telemetry)──> [ H2/PostgreSQL Database ]
         │
         │  (Asynchronous Inter-Service HTTP Proxy)
         ▼
[ Python FastAPI AI Engine ] ──────────(Execute Inference)───> [ Random Forest ML Model ]
         │
         ▼  (Return Classification & Probabilities)
[ UI Presentation Dashboard ] <─── (Render Asset Criticality Status on Client App Screen)


✨ Core Features
Multi-Runtime Interoperability: Bridges the enterprise stability of Java with the analytical ecosystem of Python.

Predictive ML Inference: Analyzes physical parameters (Temperature, Vibration Amplitude, Operational Runtime) to output failure probabilities.

Fail-Secure System Topology: The Java orchestrator includes fallback error-boundaries; if the AI service drops, the backend safeguards operations and logs a connection bypass without crashing.

Lightweight Client Dashboard: Pure JavaScript presentation layer utilizing non-blocking asynchronous Fetch API handlers.

🛠️ Technology Stack
Enterprise Backend: Java 17, Spring Boot 3.x, Spring Data JPA, Hibernate

Data Science & ML Engine: Python 3.10, Scikit-Learn, FastAPI, Uvicorn, NumPy, Joblib

Data Layer: H2 In-Memory Database (configured for zero-setup local profiling) / PostgreSQL ready

User Interface: HTML5, CSS3, Modern ES6 JavaScript

predictive-maintenance-system/
├── ai-engine/                  # Python Machine Learning Microservice
│   ├── src/
│   │   ├── __init__.py
│   │   ├── app.py              # FastAPI application server routing
│   │   └── model_predictor.py  # Random Forest inference engine & bootstrapping
│   ├── requirements.txt        # Python external dependencies
│   └── Dockerfile              # AI engine container deployment config
├── backend-orchestrator/       # Java Enterprise Service Gateway
│   ├── src/main/java/com/system/
│   │   ├── Application.java    # Spring Boot Main Entrypoint
│   │   ├── controller/         # REST API Routing Endpoints
│   │   ├── entity/             # Relational Database Hibernate Models
│   │   ├── repository/         # JPA Data Abstraction Interfaces
│   │   └── service/            # Core Business Logic Execution
│   ├── pom.xml                 # Maven Dependency Management
│   └── Dockerfile              # Java core environment configuration
├── frontend-dashboard/         # Client presentation web interface
│   └── index.html              # Dynamic telemetry display UI
└── README.md                   # System documentation


🏃 Getting Started & Local Setup
📋 Prerequisites
Ensure you have the following installed locally:

Java Development Kit (JDK) 17 or higher

Python 3.10+ & pip

Apache Maven ---

🔥 Step-by-Step Execution Plan
1. Spin Up the Python AI Engine
Navigate to the AI directory, set up your virtual environment, install requirements, and execute the server:

cd ai-engine

# Initialize and activate virtual environment
python -m venv venv
source venv/bin/activate  # On Windows use: venv\Scripts\activate

# Install dependencies
pip install -r requirements.txt

# Run server on port 8000
uvicorn src.app:app --host 0.0.0.0 --port 8000

2. Start the Java Backend Gateway
Open a new terminal session, navigate to the orchestrator directory, and build/run the jar archive via Maven:

cd backend-orchestrator

# Compile code and package executable artifact
mvn clean package

# Fire up the Spring Boot Application on port 8080
java -jar target/orchestrator-0.0.1-SNAPSHOT.jar

3. Launch the Dashboard Client UI
Since the client application layer uses standard web protocols and avoids heavy external dependencies:

Locate the file frontend-dashboard/index.html.

Double-click to open it natively in any modern web browser (Chrome, Safari, Edge, Firefox).



