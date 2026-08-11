# 🚗 Galerist

### Car Dealership Management REST API

A RESTful backend application for managing car dealership operations, built with **Java, Spring Boot, Spring Security, JPA/Hibernate and PostgreSQL**.

The application provides vehicle, dealership, customer, account and sales management together with **JWT-based authentication, refresh token management and TCMB EVDS currency integration**.

---

## ✨ Features

* 🔐 JWT-based authentication
* ♻️ Refresh token management
* 🔒 Spring Security integration
* 🔑 BCrypt password hashing
* 🚗 Vehicle management
* 🏢 Dealership management
* 👤 Customer management
* 💳 Account and balance management
* 📍 Address management
* 💰 Vehicle sales management
* 💱 TCMB EVDS currency integration
* 🔄 Currency conversion during vehicle sales
* ⚠️ Centralized exception handling
* 🗃️ PostgreSQL persistence
* 🧩 DTO-based API architecture
* 🔗 JPA entity relationships
* 💾 Transactional business operations

---

# 🏗️ Architecture

The application follows a layered architecture designed to separate responsibilities between the API, business and persistence layers.

```mermaid
flowchart LR

    Client["Client"]

    Security["Spring Security"]

    Controller["REST Controllers"]

    Service["Service Layer"]

    Repository["Repository Layer"]

    Database[("PostgreSQL")]

    Client --> Security
    Security --> Controller
    Controller --> Service
    Service --> Repository
    Repository --> Database
```

### Application Layers

| Layer                   | Responsibility                                   |
| ----------------------- | ------------------------------------------------ |
| **Controller**          | Handles HTTP requests and API responses          |
| **Service**             | Contains business logic                          |
| **Repository**          | Provides database access through Spring Data JPA |
| **Model**               | Represents persistent domain entities            |
| **DTO**                 | Separates API contracts from persistence models  |
| **Config**              | Application and security configuration           |
| **JWT**                 | Token generation and authentication filtering    |
| **Exception / Handler** | Centralized error handling                       |
| **Utils**               | Shared utility functionality                     |

---

# 🔐 Authentication

Authentication is implemented using **Spring Security and JWT**.

The authentication process validates the user's credentials and generates an access token that is used for subsequent protected requests.

```mermaid
sequenceDiagram

    participant Client
    participant Controller
    participant Security
    participant Database
    participant JWT

    Client->>Controller: Login
    Controller->>Security: Authenticate credentials
    Security->>Database: Find user
    Database-->>Security: User
    Security-->>Controller: Authentication successful
    Controller->>JWT: Generate access token
    JWT-->>Controller: JWT
    Controller-->>Client: Authentication response
```

Protected requests use the standard Bearer authentication scheme:

```http
Authorization: Bearer <access-token>
```

---

# ♻️ Refresh Token

Refresh tokens are persisted in the database and associated with users.

The refresh token flow allows the client to obtain a new access token without requiring the user to authenticate again.

```mermaid
flowchart LR

    Client["Client"]

    Request["Refresh Token Request"]

    Service["Authentication Service"]

    Database[("PostgreSQL")]

    Validation["Expiration Validation"]

    JWT["Generate New JWT"]

    Response["New Access Token"]

    Client --> Request
    Request --> Service
    Service --> Database
    Database --> Validation
    Validation --> JWT
    JWT --> Response
    Response --> Client
```

---

# 🚗 Vehicle & Dealership Domain

The application models the main entities required for a dealership management system.

```mermaid
erDiagram

    USER ||--o{ REFRESH_TOKEN : owns

    CUSTOMER ||--|| ACCOUNT : has
    CUSTOMER ||--|| ADDRESS : has

    GALLERIST ||--|| ADDRESS : has

    GALLERIST ||--o{ GALLERIST_CAR : manages
    CAR ||--o{ GALLERIST_CAR : assigned

    CUSTOMER ||--o{ SALED_CAR : purchases
    CAR ||--o{ SALED_CAR : sold
    GALLERIST ||--o{ SALED_CAR : sells
```

### Core Domain

**User**

Handles authentication and user identity.

**Car**

Represents vehicles managed by the dealership.

**Gallerist**

Represents the dealership.

**Customer**

Represents vehicle buyers.

**Account**

Stores customer financial information and balance.

**Address**

Stores customer and dealership address information.

**GalleristCar**

Represents the relationship between a dealership and a vehicle.

**SaledCar**

Represents a completed vehicle sale.

**RefreshToken**

Stores refresh token information and expiration data.

---

# 💰 Vehicle Sale Flow

The vehicle sale process contains the main business rules of the application.

```mermaid
flowchart TD

    Request["Sale Request"]

    Car["Find Vehicle"]

    Customer["Find Customer"]

    Gallerist["Find Dealership"]

    Status{"Vehicle Available?"}

    Currency["Retrieve Exchange Rate"]

    Conversion["Currency Conversion"]

    Balance{"Sufficient Balance?"}

    Sale["Create Sale"]

    VehicleUpdate["Update Vehicle Status"]

    AccountUpdate["Update Customer Account"]

    Complete["Sale Completed"]

    Request --> Car
    Car --> Customer
    Customer --> Gallerist
    Gallerist --> Status

    Status -->|No| Error["Reject Request"]

    Status -->|Yes| Currency
    Currency --> Conversion
    Conversion --> Balance

    Balance -->|No| Insufficient["Insufficient Balance"]

    Balance -->|Yes| Sale

    Sale --> VehicleUpdate
    VehicleUpdate --> AccountUpdate
    AccountUpdate --> Complete
```

The sale process includes:

* Vehicle validation
* Customer validation
* Dealership validation
* Vehicle availability validation
* Currency conversion
* Customer balance validation
* Sale creation
* Vehicle status update
* Account update

These related operations are handled transactionally to maintain database consistency.

---

# 💱 TCMB EVDS Integration

The application integrates with the **Turkish Central Bank EVDS API** to retrieve currency exchange rates.

The USD exchange rate is used during the vehicle sale process for currency conversion.

```mermaid
flowchart LR

    Application["Spring Boot Application"]

    Service["CurrencyRatesService"]

    EVDS["TCMB EVDS"]

    DTO["CurrencyRatesResponse"]

    Application --> Service
    Service --> EVDS
    EVDS --> Service
    Service --> DTO
```

The application uses the following USD exchange rate series:

```text
TP.DK.USD.A
```

The EVDS API key is supplied through an environment variable and is not stored in the source code.

---

# 📦 DTO Architecture

The API uses separate request and response DTOs instead of exposing persistence entities directly.

```mermaid
flowchart LR

    Client["Client"]

    RequestDTO["Request DTO"]

    Controller["Controller"]

    Service["Service"]

    Entity["Entity"]

    Repository["Repository"]

    Database[("PostgreSQL")]

    Client --> RequestDTO
    RequestDTO --> Controller
    Controller --> Service
    Service --> Entity
    Entity --> Repository
    Repository --> Database
```

This separation keeps the API contract independent from the database model and makes the application easier to maintain and evolve.

---

# ⚠️ Exception Handling

The application uses centralized exception handling for consistent API error responses.

```mermaid
flowchart LR

    Controller["Controller"]

    Service["Service"]

    Exception["BaseException"]

    Handler["GlobalExceptionHandler"]

    Error["ApiError"]

    Response["HTTP Response"]

    Controller --> Service
    Service --> Exception
    Exception --> Handler
    Handler --> Error
    Error --> Response
```

The exception handling structure includes:

* Custom application exceptions
* Error message types
* Global exception handling
* Authentication entry point
* Structured API error responses

---

# 📁 Project Structure

```text
src/
└── main/
    ├── java/
    │   └── com/batutemizer/galerist/
    │       │
    │       ├── config/
    │       │   ├── AppConfig.java
    │       │   └── SecurityConfig.java
    │       │
    │       ├── controller/
    │       │
    │       ├── dto/
    │       │
    │       ├── enums/
    │       │
    │       ├── exception/
    │       │
    │       ├── handler/
    │       │
    │       ├── jwt/
    │       │
    │       ├── model/
    │       │
    │       ├── repository/
    │       │
    │       ├── service/
    │       │   └── impl/
    │       │
    │       └── utils/
    │
    └── resources/
        └── application.properties
```

---

# 🛠️ Technology Stack

| Technology          | Purpose                         |
| ------------------- | ------------------------------- |
| **Java 21**         | Programming language            |
| **Spring Boot**     | Backend framework               |
| **Spring Web**      | REST API development            |
| **Spring Security** | Authentication and security     |
| **JWT**             | Token-based authentication      |
| **Spring Data JPA** | Data persistence                |
| **Hibernate**       | ORM                             |
| **PostgreSQL**      | Relational database             |
| **BCrypt**          | Password hashing                |
| **Maven**           | Build and dependency management |
| **RestTemplate**    | External API communication      |
| **TCMB EVDS**       | Currency exchange rates         |

---

# ⚙️ Getting Started

## Prerequisites

Make sure the following are installed:

* Java 21+
* PostgreSQL
* Git
* Maven or Maven Wrapper

---

## 1. Clone the Repository

```bash
git clone https://github.com/batutemizer/galerist-spring-boot.git
```

```bash
cd galerist-spring-boot
```

---

## 2. Configure PostgreSQL

Create a PostgreSQL database and configure the connection.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/library2
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}

spring.jpa.properties.hibernate.default_schema=galerist
spring.jpa.hibernate.ddl-auto=update
```

---

## 3. Configure Environment Variables

The application requires sensitive configuration to be supplied through environment variables.

### Windows PowerShell

```powershell
$env:DB_PASSWORD="your_database_password"
$env:EVDS_API_KEY="your_evds_api_key"
$env:JWT_SECRET="your_jwt_secret"
```

### Linux / macOS

```bash
export DB_PASSWORD="your_database_password"
export EVDS_API_KEY="your_evds_api_key"
export JWT_SECRET="your_jwt_secret"
```

> Never commit database passwords, API keys or JWT secrets to the repository.

---

## 4. Run the Application

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

---

# 🔒 Security Configuration

Sensitive values are intentionally excluded from version control.

The following environment variables are used:

| Variable       | Description         |
| -------------- | ------------------- |
| `DB_PASSWORD`  | PostgreSQL password |
| `EVDS_API_KEY` | TCMB EVDS API key   |
| `JWT_SECRET`   | JWT signing secret  |

Example configuration:

```properties
spring.datasource.password=${DB_PASSWORD}
```

Sensitive local configuration files should remain outside version control.

---

# 🧪 Testing

Spring Boot test infrastructure is included under:

```text
src/test/
```

The project can be extended with additional unit and integration tests as development continues.

---

# 📌 API

The application exposes REST endpoints for:

* Authentication
* Users
* Cars
* Customers
* Accounts
* Addresses
* Dealerships
* Dealership–Car relationships
* Vehicle sales
* Currency rates
* Refresh tokens

For API exploration, tools such as **Postman** can be used to send requests and test protected endpoints with JWT authentication.

---

# 🔮 Future Development

Possible future improvements include:

* Swagger / OpenAPI documentation
* Expanded unit and integration test coverage
* Docker and Docker Compose support
* CI/CD pipeline
* API versioning
* Pagination and sorting
* Production-grade logging
* Monitoring and observability

---

# 👨‍💻 Author

**Batu Temizer**

Java & Spring Boot Backend Developer

[GitHub](https://github.com/batutemizer)

---

<p align="center">
  Built with ☕ Java & Spring Boot
</p>
