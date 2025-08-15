# OTP-Service
OTP-Based Mobile Authentication Service with JWT Secure, passwordless login via mobile OTP. Sends OTP through Twilio, validates it, and issues JWTs for seamless access to protected APIs. Built with Spring Boot and MySQL, fully configurable, and ready for modern mobile apps.

---

# OTP-Based Mobile Authentication Service with JWT

**Secure, passwordless login for modern mobile apps.** Users authenticate using only their mobile number, receive a time-limited OTP via Twilio, and get a JWT token to access protected APIs.

---

## **Features**

* 🔒 **Passwordless authentication** via mobile OTP
* 📱 **Twilio integration** for sending OTPs
* 🛡️ **JWT-based stateless authentication** for secure API access
* 🗄️ **MySQL backend** with repository abstraction (can switch to Redis easily)
* 🧩 Modular architecture with **service, repository, and filter layers**
* 📊 **Professional logging** and structured error handling

---

## **Getting Started**

### **Prerequisites**

* Java 17+
* Spring Boot 3+
* MySQL 8+
* Twilio Account

### **Setup**

1. Clone the repository:

   ```bash
   git clone https://github.com/yourusername/otp-jwt-service.git
   cd otp-jwt-service
   ```
2. Configure `application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/otp_service_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=your_mysql_password

   twilio.account-sid=YOUR_TWILIO_SID
   twilio.auth-token=YOUR_TWILIO_AUTH_TOKEN
   twilio.from-number=+1234567890

   jwt.secret=YOUR_JWT_SECRET_KEY
   jwt.expiration=3600000
   ```
3. Run the application:

   ```bash
   ./mvnw spring-boot:run
   ```

---

## **API Endpoints**

| Endpoint            | Method   | Description                               |
| ------------------- | -------- | ----------------------------------------- |
| `/auth/send-otp`    | POST     | Send OTP to user’s phone number           |
| `/auth/verify-otp`  | POST     | Verify OTP and return JWT                 |
| `/api/protected/**` | GET/POST | Example protected endpoints requiring JWT |

**Example Request (Send OTP):**

```json
POST /auth/send-otp
{
  "phoneNumber": "+911234567890"
}
```

**Example Response (Verify OTP):**

```json
POST /auth/verify-otp
{
  "phoneNumber": "+911234567890",
  "otp": "123456"
}
```

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

## **How It Works**

1. User enters **mobile number** → server generates OTP → sends via Twilio
2. User submits **OTP** → server validates → generates JWT
3. User uses JWT to access **protected APIs**

---

## **Logging and Monitoring**

* Logs structured for **easy debugging**
* Console + file logging enabled
* Can be integrated with ELK or monitoring tools for production

---

## **Future Enhancements**

* Swap MySQL with Redis for faster OTP storage
* Add **rate limiting** per phone number
* Multi-tenant audience support in JWT
* SMS template customization per use case

---
