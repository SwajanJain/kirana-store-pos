# Local POS Pro - Spring Boot Backend

Enterprise-grade REST API for Kirana Store Point of Sale and Inventory Management System.

## 🚀 Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 14+

### Setup

```bash
# 1. Create PostgreSQL database
psql -U postgres
CREATE DATABASE local_pos_dev;
CREATE USER pos_user WITH PASSWORD 'pos_password';
GRANT ALL PRIVILEGES ON DATABASE local_pos_dev TO pos_user;
\q

# 2. Update application.properties if needed
# Edit: src/main/resources/application.properties
# Set your database credentials

# 3. Build the project
mvn clean install

# 4. Run the application
mvn spring-boot:run
```

The API will start on `http://localhost:8080`

## 📚 API Documentation

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Health Check**: http://localhost:8080/actuator/health
- **API Base URL**: http://localhost:8080/api/v1

## 🏗️ Architecture

```
src/main/java/com/localpos/backend/
├── entity/          # JPA entities (8 tables)
├── repository/      # Spring Data JPA repositories
├── service/         # Business logic layer
├── controller/      # REST API endpoints
├── dto/             # Data Transfer Objects
├── security/        # JWT authentication & authorization
├── exception/       # Global exception handling
├── config/          # Spring configuration
└── util/            # Utility classes
```

## 🔐 Authentication

### Register

```bash
POST /api/v1/auth/register
Content-Type: application/json

{
  "email": "admin@store.com",
  "password": "admin123",
  "fullName": "Store Owner",
  "role": "owner"
}
```

### Login

```bash
POST /api/v1/auth/login
Content-Type: application/json

{
  "email": "admin@store.com",
  "password": "admin123"
}

Response:
{
  "success": true,
  "data": {
    "token": "eyJhbGci...",
    "type": "Bearer",
    "user": { ... }
  }
}
```

### Use Token

```bash
Authorization: Bearer eyJhbGci...
```

## 🎯 Key Features

- ✅ JWT-based authentication with role-based access control
- ✅ RESTful API with CRUD operations for all entities
- ✅ Transaction management for sale processing
- ✅ Stock movement tracking and audit trail
- ✅ Credit (Udhaar) management with transaction history
- ✅ Dashboard analytics with KPIs
- ✅ Low stock and expiring product alerts
- ✅ Pagination, sorting, and filtering
- ✅ Global exception handling
- ✅ Request validation
- ✅ Swagger API documentation
- ✅ CORS support

## 📊 Database Schema

**Entities:**
1. User - Authentication and authorization
2. Product - Inventory management
3. Customer - Customer information and credit tracking
4. Sale - Transaction/bill records
5. SaleItem - Line items in a sale
6. CreditTransaction - Credit history and payments
7. StockMovement - Inventory audit trail
8. StoreSetting - Store configuration

## 🔧 Configuration

### application.properties

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/local_pos_dev
spring.datasource.username=pos_user
spring.datasource.password=pos_password

# JWT
jwt.secret=your-secret-key-min-256-bits
jwt.expiration=86400000

# CORS
cors.allowed-origins=http://localhost:8080,http://localhost:5173
```

## 🚦 API Endpoints

### Authentication
- `POST /api/v1/auth/register` - Register new user
- `POST /api/v1/auth/login` - Login and get JWT token

### Products
- `GET /api/v1/products` - List all products (paginated)
- `GET /api/v1/products/{id}` - Get product by ID
- `GET /api/v1/products/barcode/{barcode}` - Get product by barcode
- `POST /api/v1/products` - Create new product
- `PUT /api/v1/products/{id}` - Update product
- `DELETE /api/v1/products/{id}` - Delete product (soft delete)
- `GET /api/v1/products/low-stock` - Get low stock items
- `GET /api/v1/products/expiring` - Get expiring items

### Customers
- `GET /api/v1/customers` - List all customers
- `GET /api/v1/customers/{id}` - Get customer by ID
- `POST /api/v1/customers` - Create new customer
- `PUT /api/v1/customers/{id}` - Update customer
- `DELETE /api/v1/customers/{id}` - Delete customer

### Sales
- `GET /api/v1/sales` - List all sales
- `GET /api/v1/sales/{id}` - Get sale by ID
- `POST /api/v1/sales` - Create sale (checkout)
- `GET /api/v1/sales/today` - Today's sales
- `GET /api/v1/sales/date-range` - Sales by date range

### Credit Management
- `GET /api/v1/credit` - List outstanding credit accounts
- `POST /api/v1/credit/payment` - Record credit payment
- `GET /api/v1/credit/customer/{id}` - Customer credit history

### Dashboard
- `GET /api/v1/dashboard` - Dashboard summary with KPIs
- `GET /api/v1/dashboard/alerts` - Low stock and expiring alerts

## 👥 User Roles

| Role | Permissions |
|------|-------------|
| **owner** | Full access to all endpoints |
| **cashier** | POS, products, customers, credit (no delete) |
| **staff** | Products only (view, create, update stock) |

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=ProductServiceTest
```

## 📦 Build for Production

```bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/backend-1.0.0.jar

# With custom profile
java -jar target/backend-1.0.0.jar --spring.profiles.active=prod
```

## 🐳 Docker Support

```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

```bash
# Build image
docker build -t local-pos-backend .

# Run container
docker run -p 8080:8080 local-pos-backend
```

## 📝 Development

### Adding New Entity

1. Create entity in `entity/` package
2. Create repository in `repository/` package
3. Create DTOs in `dto/` package
4. Create service in `service/` package
5. Create controller in `controller/` package
6. Add to SecurityConfig if needed
7. Write tests

### Code Style

- Follow Java naming conventions
- Use Lombok for boilerplate reduction
- Use `@Transactional` for service methods
- Use `@Valid` for request validation
- Use constructor injection with Lombok's `@RequiredArgsConstructor`

## 🔍 Troubleshooting

### Database Connection Error

```bash
# Check PostgreSQL is running
pg_isready

# Check database exists
psql -U postgres -l
```

### Port Already in Use

```bash
# Find process using port 8080
lsof -i :8080

# Kill process
kill -9 <PID>

# Or change port in application.properties
server.port=8081
```

### JWT Token Errors

- Ensure `jwt.secret` is at least 256 bits (32 characters)
- Check token expiration time
- Verify Authorization header format: `Bearer <token>`

## 📖 Additional Documentation

- See `SPRING_BOOT_BACKEND_COMPLETE.md` for complete implementation details
- See `BACKEND_ARCHITECTURE.md` for architecture decisions
- See `API_REFERENCE.md` for detailed API documentation

## 🤝 Contributing

1. Create feature branch
2. Make changes
3. Write tests
4. Submit pull request

## 📄 License

MIT

---

**Built with Spring Boot 3.2.5, Java 17, PostgreSQL**
