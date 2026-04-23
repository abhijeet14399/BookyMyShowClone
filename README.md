# BookMyShow Backend

A Spring Boot REST API for a movie ticket booking system.

## Project Structure

```
src/main/java/com/bookmyshow/
├── BookMyShowApplication.java
├── controller/
│   ├── BookingController.java (GET /bookings IMPLEMENTED)
│   ├── UserController.java
│   ├── MovieController.java
│   ├── TheatreController.java
│   ├── ScreenController.java
│   ├── SeatController.java
│   ├── ShowController.java
│   └── TicketController.java
├── service/
│   ├── BookingService.java
│   ├── UserService.java
│   ├── MovieService.java
│   ├── TheatreService.java
│   ├── ScreenService.java
│   ├── SeatService.java
│   ├── ShowService.java
│   └── TicketService.java
├── repository/
│   ├── BookingRepository.java
│   ├── UserRepository.java
│   ├── MovieRepository.java
│   ├── TheatreRepository.java
│   ├── ScreenRepository.java
│   ├── SeatRepository.java
│   ├── ShowRepository.java
│   └── TicketRepository.java
└── entity/
    ├── User.java
    ├── Movie.java
    ├── Theatre.java
    ├── Screen.java
    ├── Seat.java
    ├── Show.java
    ├── Booking.java
    └── Ticket.java
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Setup Instructions

### 1. Database Setup

Create the database in MySQL:
```sql
CREATE DATABASE bookmyshow;
```

Ensure MySQL is running on `localhost:3306` with:
- Username: `root`
- Password: `root`

(Update `application.properties` if using different credentials)

### 2. Build and Run

```bash
cd C:\Users\Abhijeet\Documents\BookMyShow

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Database Tables

Tables will be automatically created by Hibernate on first run due to `spring.jpa.hibernate.ddl-auto=update` setting.

## API Endpoints

### Implemented Endpoint

**GET /bookings** - Returns all bookings
```bash
curl http://localhost:8080/bookings
```

### Placeholder Endpoints (Not Implemented)

- **Users**: GET/POST/PUT/DELETE `/users`
- **Movies**: GET/POST/PUT/DELETE `/movies`
- **Theatres**: GET/POST/PUT/DELETE `/theatres`
- **Screens**: GET/POST/PUT/DELETE `/screens`
- **Seats**: GET/POST/PUT/DELETE `/seats`
- **Shows**: GET/POST/PUT/DELETE `/shows`
- **Tickets**: GET/POST/PUT/DELETE `/tickets`
- **Bookings (Other)**: GET/POST/PUT/DELETE `/bookings/{id}`

## Entity Relationships

- **User** (1) ← → (Many) **Booking**
- **Movie** (1) ← → (Many) **Show**
- **Theatre** (1) ← → (Many) **Screen**
- **Screen** (1) ← → (Many) **Seat**
- **Screen** (1) ← → (Many) **Show**
- **Show** (1) ← → (Many) **Booking**
- **Booking** (1) ← → (Many) **Ticket**
- **Seat** (1) ← → (Many) **Ticket**

## Next Steps

Implement the business logic in service layer interfaces and add implementation classes. Update controller endpoints to utilize the service layer.

## Technology Stack

- Spring Boot 3.2.0
- Spring Data JPA
- Hibernate ORM
- MySQL 8.0
- Lombok
- Maven

