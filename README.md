# FirstClub Membership Program Backend

## Overview

This project is the backend system for the FirstClub Membership Program, a subscription-based service with tiered benefits. It provides a complete, functional, and robust set of APIs to manage membership plans, user subscriptions, dynamic tier qualifications, and more. The system is designed to be extensible, modular, and ready for integration with a front-end application.

This implementation successfully fulfills all requirements of the original problem statement, with a strong focus on good software design principles and best practices.

## Features

- **Membership Plans**: Users can choose from multiple subscription plans with different durations and pricing.
  - ✅ Monthly, Quarterly, and Yearly options.
- **Tiered Memberships**: A multi-level tier system (e.g., Silver, Gold, Platinum) where each tier unlocks progressively better benefits.
- **Configurable Benefits**: Each tier's benefits (e.g., free delivery, discounts, early access) are configurable.
- **Dynamic Tier Qualification**: A rule engine automatically determines a user's eligibility for different tiers based on criteria such as:
  - ✅ Number of orders placed within a time window.
  - ✅ Total value of orders placed within a time window.
  - ✅ Membership in specific user cohorts (e.g., "VIP").
- **Core User Actions**: A full suite of APIs for users to manage their membership:
  - ✅ View all available plans and tiers.
  - ✅ Subscribe to a new membership.
  - ✅ Upgrade or Downgrade the current membership tier.
  - ✅ Cancel an active subscription.
  - ✅ Track current membership status and expiry date.
- **Order Tracking**: An endpoint to log user orders, which feeds into the tier qualification engine.

## Technology Stack

- **Java 17**
- **Spring Boot 3.3.2**
- **Spring Data MongoDB**: Database interaction
- **MongoDB**: NoSQL Database
- **Maven**: Dependency Management
- **SpringDoc OpenAPI 3 (Swagger)**: API Documentation and Testing

## Architectural Highlights

This project was designed with clean architecture and best practices in mind.

1.  **Separation of Concerns**: The code is organized into standard layers (Controller, Service, Repository) to ensure maintainability and clarity.
2.  **Rule Engine Abstraction**: The `TierRuleEngine.java` class is a key architectural feature. It isolates the complex business logic for tier qualification into a single, dedicated component. This makes the rules easy to understand, modify, and test without impacting the rest of the application.
3.  **Configuration-Driven**: Key business parameters, like the 30-day evaluation window for tier upgrades, are managed in `application.yml`, allowing for adjustments without code changes.
4.  **Concurrency Handling**: The system is designed for a multi-user environment. It uses **Optimistic Locking** (`@Version` annotation in `Membership.java`) to prevent race conditions and ensure data consistency when multiple operations try to modify the same membership record simultaneously.

## Prerequisites

- **JDK 17** or later
- **Maven 3.6** or later
- **MongoDB**: An instance must be running on `mongodb://localhost:27017`.

## How to Run

1.  **Clone the Repository**
    ```bash
    git clone <your-repository-url>
    cd firstclub-membership
    ```

2.  **Ensure MongoDB is Running**
    Make sure your local MongoDB server is active. The application will create a database named `firstclub` on startup.

3.  **Run the Application**
    Use the Spring Boot Maven plugin to start the server:
    ```bash
    mvn spring-boot:run
    ```
    The application will start on `http://localhost:8080`.

    > **Note on Port Conflicts**: If the application fails to start because port 8080 is in use, you can either stop the other process or change the port by editing the `server.port` property in `src/main/resources/application.yml`.

4.  **Access API Documentation**
    Once the application is running, you can access the interactive Swagger UI to explore and test all the API endpoints:
    [**http://localhost:8080/swagger-ui/index.html**](http://localhost:8080/swagger-ui/index.html)

## API Endpoints

Here is a detailed guide to the available API endpoints.

### Public Endpoints

These endpoints are for fetching general information.

| Method | Endpoint          | Description                   |
| :----- | :---------------- | :---------------------------- |
| `GET`  | `/api/plans`      | Get a list of all membership plans. |
| `GET`  | `/api/tiers`      | Get a list of all membership tiers. |

### User Endpoints

| Method | Endpoint          | Description                   |
| :----- | :---------------- | :---------------------------- |
| `POST` | `/api/users`      | Creates a new user profile.   |
| `GET`  | `/api/users`      | Retrieves all users.          |
| `GET`  | `/api/users/{userId}` | Retrieves a single user by their ID. |

**Create User Example:**
```bash
curl -X POST "http://localhost:8080/api/users" \
-H "Content-Type: application/json" \
-d 
{
  "name": "Saurabh"
}
```

### Membership Endpoints

All these endpoints are prefixed with `/api/users/{userId}`.

| Method | Endpoint              | Description                                       |
| :----- | :-------------------- | :------------------------------------------------ |
| `POST` | `/subscribe`          | Subscribes a user to a specific plan and tier.    |
| `GET`  | `/membership`         | Gets the user\'s current active membership details. |
| `POST` | `/cancel`             | Cancels the user\'s active membership.            |
| `POST` | `/upgrade`            | Upgrades the user\'s tier.                        |
| `POST` | `/downgrade`          | Downgrades the user\'s tier.                      |
| `POST` | `/track-order`        | Tracks a new order for the user.                  |

---

#### **Subscribe**
Subscribes a user to a plan. The user must not have an active subscription.

- **Request Body**: `SubscribeRequest`
  ```json
  {
    "planId": "monthly",
    "tierId": "silver"
  }
  ```
- **Example `curl`**:
  ```bash
  curl -X POST "http://localhost:8080/api/users/1/subscribe" \
  -H "Content-Type: application/json" \
  -d '{"planId": "monthly", "tierId": "silver"}'
  ```

---

#### **Change Tier (Upgrade/Downgrade)**
Changes the tier of an active membership.

- **Request Body**: `ChangeTierRequest`
  ```json
  {
    "targetTierId": "gold"
  }
  ```
- **Example `curl`**:
  ```bash
  curl -X POST "http://localhost:8080/api/users/1/upgrade" \
  -H "Content-Type: application/json" \
  -d '{"targetTierId": "gold"}'
  ```

---

#### **Track Order**
Adds an order to the user\'s history. This is used by the rule engine to determine tier qualification.

- **Query Parameter**: `amountMinor` (long) - The order value in the smallest currency unit (e.g., paise, cents).
- **Example `curl`**:
  ```bash
  curl -X POST "localhost:8080/api/users/1/track-order?amountMinor=5000"
  ```