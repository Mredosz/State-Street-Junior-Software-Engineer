# Car Rental System

A full-stack car rental application built with **Java, Spring Boot, React, TypeScript and PostgreSQL**. The application allows users to browse available vehicles, create rental reservations and search existing reservations.

## Technologies

### Backend
- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- JUnit 5
- Mockito

### Frontend
- React
- TypeScript
- Vite
- Tailwind CSS
- React Router
- TanStack Query

## Features

### Vehicle Management
- Browse available vehicles.
- View vehicle details, including make, model, type and daily rental rate.
- Display vehicle images.

### Reservations
- Create a new reservation by selecting a vehicle type and rental period.
- Provide customer details during the reservation process.
- Automatically find an available vehicle matching the selected type.
- Calculate the total rental cost on the backend.
- Validate reservation dates and customer age.
- Prevent overlapping reservations for the same vehicle.

### Reservation Search
- Browse all reservations.
- Search reservations by customer phone number.
- Search reservations within a specified date range.
- Display reservation details, customer information, rental period and total cost.

### Error Handling
- Centralized exception handling using `@RestControllerAdvice`.
- Appropriate HTTP status codes and error messages.
- Frontend handling of loading, success and error states.

## Requirements

Before running the application, make sure you have installed:

- Java 21.
- Maven.
- Node.js and npm.
- PostgreSQL.

## Configuration

### Backend

Configure the PostgreSQL connection in `backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/carrental
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
```

Adjust the database credentials and other configuration properties to match your local environment.

### Frontend

Create a `.env` file in the frontend directory:

```env
VITE_BACKEND_BASE_URL=http://localhost:8080
```

Change the URL if your backend uses a different address or port.

## Running the Application

### 1. Start PostgreSQL

Create a database named `carrental` and make sure the database server is running.

### 2. Start the Backend

Navigate to the backend directory:

```bash
cd backend
```

Run the Spring Boot application:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend will be available at:

```text
http://localhost:8080
```

### 3. Start the Frontend

Open another terminal and navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend will be available at the address displayed by Vite, usually:

```text
http://localhost:5173
```

## Running Tests

To execute backend tests, navigate to the backend directory and run:

```bash
./mvnw test
```

On Windows:

```bash
mvnw.cmd test
```

## Application Pages

| Page | Description |
|---|---|
| `/cars` | Browse available vehicles |
| `/reservations` | Browse and search reservations |
| `/reservations/new` | Create a new reservation |

Opening `/` redirects to `/cars`.

## Business Rules

- A customer must be at least 18 years old to make a reservation.
- The reservation end date must be later than the start date.
- A vehicle cannot have overlapping reservations.
- The backend selects an available vehicle matching the requested vehicle type.
- The total reservation cost is calculated by the backend.

---
