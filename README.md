# EcoTrack - Environmental Monitoring System

EcoTrack is an advanced Spring Boot application for environmental monitoring, featuring sensor data collection, analytics, alerts, and user management.

## Features

- **Sensor Management**: CRUD operations for environmental sensors (temperature, humidity, air quality)
- **Data Collection**: Real-time sensor readings with timestamps
- **Alert System**: Configurable alerts for environmental thresholds
- **User Management**: Role-based access (Admin, User)
- **JWT Authentication**: Secure API access with JSON Web Tokens
- **RESTful APIs**: Comprehensive REST endpoints for all operations
- **H2 Database**: In-memory database for development and testing
- **Analytics Ready**: Foundation for data visualization and reporting

## Technologies Used

- Spring Boot 3.4.0
- Spring Security with JWT
- Spring Data JPA
- H2 Database
- Maven
- Java 17

## Getting Started

### Prerequisites

- Java 17
- Maven 3.6+

### Installation

1. Clone the repository
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Default Users

- **Admin**: username: `admin`, password: `admin123`
- **User**: username: `user`, password: `user123`

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### Sensors
- `GET /api/sensors` - Get all sensors
- `GET /api/sensors/{id}` - Get sensor by ID
- `POST /api/sensors` - Create new sensor (Admin only)
- `PUT /api/sensors/{id}` - Update sensor (Admin only)
- `DELETE /api/sensors/{id}` - Delete sensor (Admin only)

### Readings
- `GET /api/readings` - Get all readings
- `GET /api/readings/sensor/{sensorId}` - Get readings by sensor
- `POST /api/readings` - Create new reading (Admin only)
- `GET /api/readings/{id}` - Get reading by ID
- `DELETE /api/readings/{id}` - Delete reading (Admin only)

### Alerts
- `GET /api/alerts` - Get all alerts
- `GET /api/alerts/sensor/{sensorId}` - Get alerts by sensor
- `POST /api/alerts` - Create new alert (Admin only)
- `GET /api/alerts/{id}` - Get alert by ID
- `PUT /api/alerts/{id}` - Update alert (Admin only)
- `DELETE /api/alerts/{id}` - Delete alert (Admin only)

### Users (Admin only)
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

## Database

Access H2 console at: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:ecotrackdb`
- Username: `sa`
- Password: `password`

## Security

All endpoints except `/api/auth/login` and `/api/auth/register` require JWT authentication. Include the token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

## Testing

Run tests with:

```bash
mvn test
```

## Future Enhancements

- Real-time WebSocket notifications for alerts
- Data visualization dashboards
- Integration with IoT devices
- Advanced analytics and machine learning
- Mobile app companion