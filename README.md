# 🚗 Eber-Ride - Dynamic Ride Sharing Platform

<p align="center">
  <strong>Your Trusted Ride Sharing Platform - Secure. Fast. Reliable.</strong>
</p>

---

## 🎯 **About**

**Eber Ride** is a modern, full-stack cab booking and ride-sharing platform that connects drivers and passengers seamlessly. Built with **Java, Spring Boot, React, and MySQL**, it enables users to book rides, manage driver availability, and share journeys with others. The platform also features secure authentication, real-time location tracking, in-app messaging, online payment processing, and ride management for a smooth and convenient travel experience.
### **Key Highlights**

- 🚗 Dynamic ride-sharing with real-time matching
- 📍 Live GPS tracking and route optimization
- 💬 Real-time chat between drivers and passengers
- 💳 Secure payment integration
- 🔐 JWT-based authentication with OAuth2 support
- 🗺️ Leaflet Maps integration for accurate navigation
- 📱 Responsive, modern UI with dark mode

---

## ✨ **Features**

### **For Passengers**

- 🔍 Search and book rides instantly
- 📍 Real-time ride tracking
- 💬 Chat with drivers
- ⭐ Rate and review drivers
- 💰 View ride history and expenses

### **For Drivers**

- 🚗 Offer rides and manage availability
- 📊 Earnings dashboard and analytics
- 🚦 Live navigation and route optimization
- 👥 Manage passenger requests
- 📈 Performance metrics

### **Core Features**

- 🔐 Secure authentication (Email/Password + Google OAuth2)
- 🗺️ Leaflet Maps integration for live tracking
- 💬 Real-time WebSocket messaging
- 🔔 Push notifications for ride updates
- 💳 Payment processing (Razorpay ready)
- 📱 Progressive Web App (PWA) ready
- 🌙 Dark mode UI

---

## 🛠️ **Tech Stack**

### **Frontend**

- ⚛️ **React 18** with TypeScript
- 🎨 **Tailwind CSS** for styling
- 🧩 **shadcn/ui** component library
- 🗺️ **Leaflet** for maps and geolocation
- 🔌 **WebSocket** for real-time features
- 📦 **Vite** for blazing-fast builds
- 🎭 **Framer Motion** for animations

### **Backend**

- ☕ **Spring Boot 3.x**
- 🔐 **Spring Security** with JWT
- 🌐 **Spring Data JPA** with Hibernate
- 🔌 **WebSocket** (STOMP protocol)
- 📧 **JavaMailSender** for emails
- 🗄️ **MySQL** (AWS RDS)

### **Infrastructure**

- ☁️ **AWS RDS MySQL** for database
- 🚀 **AWS EC2** (deployment ready)
- 🗺️ **Leaflet Maps**
- 🔑 **OAuth2** (Google Sign-In)

---

## 🏗️ **System Architecture**

```mermaid
graph TB
    subgraph "Frontend Layer"
        A[React App] --> B[Auth Pages]
        A --> C[Dashboard]
        A --> D[Find Ride]
        A --> E[Offer Ride]
        A --> F[Chat System]
        A --> G[Live Tracking]
    end

    subgraph "API Gateway"
        H[Spring Boot Backend]
        H --> I[REST Controllers]
        H --> J[WebSocket Handlers]
        H --> K[Security Layer]
    end

    subgraph "Business Logic"
        L[User Service]
        M[Ride Service]
        N[Matching Service]
        O[Payment Service]
        P[Notification Service]
        Q[Chat Service]
    end

    subgraph "External Services"
        R[Leaflet Maps]
        S[OAuth2 Providers]
        T[Email Service]
        U[Payment Gateway]
    end

    subgraph "Data Layer"
        V[(AWS RDS MySQL)]
    end

    A --> H
    I --> L
    I --> M
    I --> N
    I --> O
    J --> Q
    K --> S

    L --> V
    M --> V
    N --> V
    O --> V
    Q --> V

    M --> R
    N --> R
    G --> R
    P --> T
    O --> U

    style A fill:#61dafb,color:#000
    style H fill:#6db33f,color:#fff
    style V fill:#00758f,color:#fff
    style R fill:#199900,color:#fff
```

---

## 🗄️ **Database Architecture**

```mermaid
erDiagram
    USER ||--o{ RIDE : offers
    USER ||--o{ BOOKING : books
    USER ||--o{ MESSAGE : sends
    USER ||--o{ REVIEW : writes
    USER ||--|| VEHICLE_DETAILS : has

    RIDE ||--o{ BOOKING : contains
    RIDE ||--o{ REVIEW : receives

    BOOKING ||--o{ PAYMENT : has

    USER {
        bigint id PK
        string email UK
        string password
        string firstName
        string lastName
        string phoneNumber
        string profileImageUrl
        datetime createdAt
        datetime updatedAt
        enum role
    }

    VEHICLE_DETAILS {
        bigint id PK
        bigint userId FK
        string vehicleNumber UK
        string vehicleModel
        string vehicleColor
        int seatingCapacity
        string vehicleType
    }

    RIDE {
        bigint id PK
        bigint driverId FK
        string fromLocation
        string toLocation
        double fromLatitude
        double fromLongitude
        double toLatitude
        double toLongitude
        datetime departureTime
        int availableSeats
        decimal pricePerSeat
        enum status
        datetime createdAt
    }

    BOOKING {
        bigint id PK
        bigint rideId FK
        bigint passengerId FK
        int seatsBooked
        decimal totalPrice
        enum status
        datetime bookedAt
    }

    MESSAGE {
        bigint id PK
        bigint senderId FK
        bigint receiverId FK
        bigint rideId FK
        string content
        datetime sentAt
        boolean isRead
    }

    REVIEW {
        bigint id PK
        bigint rideId FK
        bigint reviewerId FK
        bigint reviewedUserId FK
        int rating
        string comment
        datetime createdAt
    }

    PAYMENT {
        bigint id PK
        bigint bookingId FK
        decimal amount
        string transactionId
        enum paymentMethod
        enum status
        datetime paidAt
    }

    style USER fill:#4CAF50,color:#fff
    style RIDE fill:#2196F3,color:#fff
    style BOOKING fill:#FF9800,color:#000
    style MESSAGE fill:#9C27B0,color:#fff
    style PAYMENT fill:#F44336,color:#fff
```

---

## 📦 **Installation**

### **Prerequisites**

- ☕ Java 17 or higher
- 📦 Node.js 18+ and npm
- 🗄️ MySQL 8.0+
- 🔐 Google OAuth2 Credentials

### **Backend Setup**

```bash
cd backend

# Configure application.properties
cp src/main/resources/application.properties.example src/main/resources/application.properties

# Install dependencies and run
./mvnw clean install
./mvnw spring-boot:run
```

### **Frontend Setup**

```bash
cd frontend

# Install dependencies
npm install

# Configure environment variables
cp .env.example .env

# Start development server
npm run dev
```

---

## ⚙️ **Configuration**

### **Backend Configuration**

Create `application.properties`:

```properties
# Database (AWS RDS MySQL)
spring.datasource.url=jdbc:mysql://your-rds-endpoint:3306/eber_ride
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# JWT
jwt.secret=your_jwt_secret_key_here
jwt.expiration=86400000

# Google OAuth2
spring.security.oauth2.client.registration.google.client-id=your_client_id
spring.security.oauth2.client.registration.google.client-secret=your_client_secret
spring.security.oauth2.client.registration.google.redirect-uri={baseUrl}/login/oauth2/code/google
spring.security.oauth2.client.registration.google.scope=profile,email

# Email
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

### **Frontend Configuration**

Create `.env`:

```env
VITE_API_URL=http://localhost:8080/api
VITE_WS_URL=ws://localhost:8080/ws
```

---

## 🚀 **Usage**

### **Starting the Application**

1. **Start Backend:**

   ```bash
   cd backend
   ./mvnw spring-boot:run
   ```

2. **Start Frontend:**

   ```bash
   cd frontend
   npm run dev
   ```

3. **Access Application:**
   - Frontend: http://localhost:5173
   - Backend API: http://localhost:8080

---

## 📚 **API Documentation**

### **Authentication Endpoints**

| Method | Endpoint             | Description       |
| ------ | -------------------- | ----------------- |
| POST   | `/api/auth/register` | Register new user |
| POST   | `/api/auth/login`    | Login user        |
| GET    | `/api/auth/me`       | Get current user  |
| POST   | `/api/auth/logout`   | Logout user       |

### **Ride Endpoints**

| Method | Endpoint              | Description            |
| ------ | --------------------- | ---------------------- |
| POST   | `/api/rides`          | Create new ride        |
| GET    | `/api/rides/search`   | Search available rides |
| GET    | `/api/rides/my-rides` | Get user's rides       |
| PUT    | `/api/rides/{id}`     | Update ride            |
| DELETE | `/api/rides/{id}`     | Cancel ride            |

### **Booking Endpoints**

| Method | Endpoint                    | Description         |
| ------ | --------------------------- | ------------------- |
| POST   | `/api/bookings`             | Book a ride         |
| GET    | `/api/bookings/my-bookings` | Get user's bookings |
| PUT    | `/api/bookings/{id}/cancel` | Cancel booking      |

### **WebSocket Endpoints**

| Endpoint                   | Description            |
| -------------------------- | ---------------------- |
| `/ws`                      | WebSocket connection   |
| `/topic/messages/{rideId}` | Subscribe to ride chat |
| `/app/chat.sendMessage`    | Send message           |

---

## 🤝 **Contributing**

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---


## 👨‍💻 **Author**

**Sagar Kumar**

- GitHub: [@sagarkumar25](https://github.com/sagarkumar25)

---

## 🙏 **Acknowledgments**

- [Spring Boot](https://spring.io/projects/spring-boot)
- [React](https://reactjs.org/)
- [shadcn/ui](https://ui.shadcn.com/)
- [Leaflet Maps](https://leafletjs.com/)
- [Tailwind CSS](https://tailwindcss.com/)

---

<p align="center">Made with ❤️ by Sagar Kumar</p>
