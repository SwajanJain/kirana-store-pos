# Local POS Pro - Backend Setup Guide

## Prerequisites

- Java 17 (OpenJDK recommended)
- Maven 3.9+
- PostgreSQL 16+ (or use H2 for development)

## Quick Start (Development Mode with H2)

### 1. Build the Project

```bash
cd /Users/swajanjain/Documents/Projects/local-pos-pro-main/backend
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
export JAVA_HOME="/opt/homebrew/opt/openjdk@17"
mvn clean install
```

### 2. Run the Application

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

The server will start on **http://localhost:8080**

### 3. Access Endpoints

- **API Base URL**: `http://localhost:8080/api/v1`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **H2 Console**: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:localpos`, User: `sa`, Password: empty)

---

## API Examples

### Authentication

#### Register a New User

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "owner@localpos.com",
    "password": "password123",
    "fullName": "Store Owner",
    "role": "OWNER"
  }'
```

**Response:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "user": {
      "id": "uuid-here",
      "email": "owner@localpos.com",
      "fullName": "Store Owner",
      "role": "OWNER",
      "isActive": true
    }
  }
}
```

#### Login

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "owner@localpos.com",
    "password": "password123"
  }'
```

**Save the token from the response** - use it in subsequent requests:
```bash
export TOKEN="your-jwt-token-here"
```

---

### Products

#### Create a Product

```bash
curl -X POST http://localhost:8080/api/v1/products \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Coca Cola 500ml",
    "description": "Refreshing soft drink",
    "category": "Beverages",
    "price": 40.00,
    "costPrice": 30.00,
    "stockQuantity": 100,
    "minStockLevel": 20,
    "unit": "pcs",
    "barcode": "8901030501234",
    "expiryDate": "2025-12-31"
  }'
```

#### Get All Products (with pagination)

```bash
curl -X GET "http://localhost:8080/api/v1/products?page=0&size=20&sortBy=name&sortOrder=asc" \
  -H "Authorization: Bearer $TOKEN"
```

#### Search Products

```bash
curl -X GET "http://localhost:8080/api/v1/products?search=coca" \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Product by Barcode

```bash
curl -X GET http://localhost:8080/api/v1/products/barcode/8901030501234 \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Low Stock Products

```bash
curl -X GET http://localhost:8080/api/v1/products/low-stock \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Expiring Products

```bash
curl -X GET http://localhost:8080/api/v1/products/expiring \
  -H "Authorization: Bearer $TOKEN"
```

---

### Customers

#### Create a Customer

```bash
curl -X POST http://localhost:8080/api/v1/customers \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Rajesh Kumar",
    "phone": "9876543210",
    "email": "rajesh@example.com",
    "address": "123 MG Road, Mumbai",
    "creditLimit": 10000.00
  }'
```

#### Get All Customers

```bash
curl -X GET "http://localhost:8080/api/v1/customers?page=0&size=20" \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Customers with Outstanding Credit

```bash
curl -X GET http://localhost:8080/api/v1/customers/with-credit \
  -H "Authorization: Bearer $TOKEN"
```

---

### Sales (POS Checkout)

#### Create a Sale - Cash Payment

```bash
curl -X POST http://localhost:8080/api/v1/sales \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": null,
    "items": [
      {
        "productId": "product-uuid-here",
        "quantity": 2,
        "discount": 0.00
      },
      {
        "productId": "another-product-uuid",
        "quantity": 1,
        "discount": 5.00
      }
    ],
    "paymentMethod": "CASH",
    "amountPaid": 100.00,
    "notes": "Walk-in customer"
  }'
```

#### Create a Sale - Credit (Udhaar)

```bash
curl -X POST http://localhost:8080/api/v1/sales \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer-uuid-here",
    "items": [
      {
        "productId": "product-uuid-here",
        "quantity": 3,
        "discount": 0.00
      }
    ],
    "paymentMethod": "CREDIT",
    "amountPaid": 0.00,
    "notes": "On credit"
  }'
```

#### Create a Sale - Partial Payment

```bash
curl -X POST http://localhost:8080/api/v1/sales \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer-uuid-here",
    "items": [
      {
        "productId": "product-uuid-here",
        "quantity": 5,
        "discount": 0.00
      }
    ],
    "paymentMethod": "PARTIAL",
    "amountPaid": 100.00,
    "notes": "Partial payment, rest on credit"
  }'
```

#### Get All Sales

```bash
curl -X GET "http://localhost:8080/api/v1/sales?page=0&size=20" \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Sales by Date Range

```bash
curl -X GET "http://localhost:8080/api/v1/sales?startDate=2025-01-01T00:00:00&endDate=2025-12-31T23:59:59" \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Sale by Bill Number

```bash
curl -X GET http://localhost:8080/api/v1/sales/bill/BILL-2025-000001 \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Today's Sales

```bash
curl -X GET http://localhost:8080/api/v1/sales/today \
  -H "Authorization: Bearer $TOKEN"
```

---

### Credit Management

#### Record a Payment

```bash
curl -X POST http://localhost:8080/api/v1/credit/payment \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer-uuid-here",
    "amount": 500.00,
    "paymentMethod": "CASH",
    "notes": "Partial payment received"
  }'
```

#### Get Customer Credit Transactions

```bash
curl -X GET http://localhost:8080/api/v1/credit/customer/customer-uuid-here \
  -H "Authorization: Bearer $TOKEN"
```

#### Get All Credit Transactions

```bash
curl -X GET "http://localhost:8080/api/v1/credit/transactions?page=0&size=20" \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Outstanding Credit Accounts

```bash
curl -X GET http://localhost:8080/api/v1/credit/outstanding \
  -H "Authorization: Bearer $TOKEN"
```

#### Get Total Outstanding Credit

```bash
curl -X GET http://localhost:8080/api/v1/credit/total \
  -H "Authorization: Bearer $TOKEN"
```

---

### Dashboard

#### Get Dashboard Data

```bash
curl -X GET http://localhost:8080/api/v1/dashboard \
  -H "Authorization: Bearer $TOKEN"
```

**Response includes:**
- Today's sales (total amount, transaction count, payment methods)
- Credit outstanding (total, number of customers)
- Inventory stats (total products, low stock count, out of stock count)
- Customer stats (total, new this month)
- Alerts (low stock products, expiring products)

---

### Store Settings

#### Get Store Settings

```bash
curl -X GET http://localhost:8080/api/v1/settings \
  -H "Authorization: Bearer $TOKEN"
```

#### Create Store Settings

```bash
curl -X POST http://localhost:8080/api/v1/settings \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "storeName": "Kumar General Store",
    "address": "Shop No. 5, Main Market, Mumbai",
    "contactNumber": "02212345678",
    "taxRate": 5.00,
    "currencySymbol": "₹",
    "receiptHeader": "Welcome to Kumar General Store!",
    "receiptFooter": "Thank you for your purchase. Visit again!",
    "minStockDefault": 10
  }'
```

#### Update Store Settings

```bash
curl -X PUT http://localhost:8080/api/v1/settings/settings-uuid-here \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "storeName": "Kumar General Store",
    "taxRate": 12.00
  }'
```

---

## Production Setup (PostgreSQL)

### 1. Install PostgreSQL

```bash
# macOS
brew install postgresql@16
brew services start postgresql@16

# Ubuntu/Debian
sudo apt-get install postgresql-16
```

### 2. Create Database

```bash
psql -U postgres
CREATE DATABASE local_pos_prod;
CREATE USER localpos_user WITH ENCRYPTED PASSWORD 'your-secure-password';
GRANT ALL PRIVILEGES ON DATABASE local_pos_prod TO localpos_user;
\q
```

### 3. Update application.properties

Use the default `application.properties` (not `-dev` profile):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/local_pos_prod
spring.datasource.username=localpos_user
spring.datasource.password=your-secure-password
```

### 4. Run in Production Mode

```bash
mvn spring-boot:run
```

Or build and run JAR:

```bash
mvn clean package
java -jar target/backend-1.0.0.jar
```

---

## Environment Variables

For production, use environment variables instead of hardcoded values:

```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/local_pos_prod
export DATABASE_USERNAME=localpos_user
export DATABASE_PASSWORD=your-secure-password
export JWT_SECRET=your-super-secret-256-bit-key-change-this
export JWT_EXPIRATION=86400000
export SERVER_PORT=8080
```

Update `application.properties`:

```properties
spring.datasource.url=${DATABASE_URL}
spring.datasource.username=${DATABASE_USERNAME}
spring.datasource.password=${DATABASE_PASSWORD}
jwt.secret=${JWT_SECRET}
jwt.expiration=${JWT_EXPIRATION}
server.port=${SERVER_PORT}
```

---

## Testing with Postman

1. **Import the API collection** (you can generate it from Swagger UI)
2. **Set up environment variables**:
   - `baseUrl`: `http://localhost:8080/api/v1`
   - `token`: `<your-jwt-token>`
3. **Add Authorization header** to all requests (except auth endpoints):
   - Type: `Bearer Token`
   - Token: `{{token}}`

---

## Troubleshooting

### Port 8080 Already in Use

Find and kill the process:
```bash
lsof -ti:8080 | xargs kill -9
```

Or change the port in `application.properties`:
```properties
server.port=8081
```

### Java Version Issues

Ensure Java 17 is being used:
```bash
java -version  # Should show version 17
export JAVA_HOME="/opt/homebrew/opt/openjdk@17"
export PATH="$JAVA_HOME/bin:$PATH"
```

### Database Connection Issues

Check PostgreSQL is running:
```bash
psql -U postgres -c "SELECT version();"
```

### Lombok Not Working

Clean and rebuild:
```bash
mvn clean install -U
```

---

## Role-Based Access

- **OWNER**: Full access to all endpoints
- **CASHIER**: Can manage sales, products, customers
- **STAFF**: Limited access (view-only for most endpoints)

Example of restricted endpoint:
```bash
# Only OWNER can delete sales
curl -X DELETE http://localhost:8080/api/v1/sales/sale-uuid-here \
  -H "Authorization: Bearer $TOKEN"
```

---

## Next Steps

1. **Integrate with Frontend**: Update your React frontend to use these API endpoints
2. **Add Sample Data**: Create some products, customers, and make test sales
3. **Configure Store Settings**: Set up your store details
4. **Test Credit Flow**: Test the credit/udhaar functionality
5. **Monitor Dashboard**: Check the analytics dashboard

---

## Support

For issues or questions:
1. Check the Swagger UI documentation at `/swagger-ui.html`
2. Review the logs in the console
3. Check the H2 console for database inspection (dev mode)

---

## Database Schema

The application automatically creates the following tables:
- `users` - User accounts with authentication
- `products` - Product catalog with stock tracking
- `customers` - Customer records with credit limits
- `sales` - Sales transactions
- `sale_items` - Individual items in each sale
- `credit_transactions` - Credit payment history
- `stock_movements` - Inventory audit trail
- `store_settings` - Store configuration

All tables include proper indexes and foreign key relationships for optimal performance.
