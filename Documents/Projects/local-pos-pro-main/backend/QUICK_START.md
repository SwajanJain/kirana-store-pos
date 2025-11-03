# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Step 1: Build the Backend

```bash
cd /Users/swajanjain/Documents/Projects/local-pos-pro-main/backend

# Set Java 17
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
export JAVA_HOME="/opt/homebrew/opt/openjdk@17"

# Build
mvn clean install
```

### Step 2: Start the Server

```bash
# Development mode (H2 in-memory database)
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Server starts at: **http://localhost:8080**

### Step 3: Register Your First User

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@store.com",
    "password": "admin123",
    "fullName": "Store Owner",
    "role": "OWNER"
  }'
```

Save the JWT token from the response.

### Step 4: Test the API

```bash
# Set your token
export TOKEN="paste-your-token-here"

# Create a product
curl -X POST http://localhost:8080/api/v1/products \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Coca Cola 500ml",
    "price": 40.00,
    "stockQuantity": 100,
    "category": "Beverages"
  }'

# Get all products
curl http://localhost:8080/api/v1/products \
  -H "Authorization: Bearer $TOKEN"
```

## 📚 Documentation

- **Complete Setup Guide**: [SETUP_GUIDE.md](SETUP_GUIDE.md)
- **API Reference**: [README.md](README.md)
- **Swagger UI**: http://localhost:8080/swagger-ui.html (when server is running)

## 🔑 Default Access

After registering, you can:
- Create products, customers
- Make sales (POS)
- Track credit (udhaar)
- View dashboard analytics

## 📦 What's Included

✅ **32 Java Files** - Complete backend
✅ **8 Database Tables** - Automatically created
✅ **50+ API Endpoints** - Ready to use
✅ **JWT Authentication** - Secure
✅ **Role-Based Access** - OWNER, CASHIER, STAFF
✅ **Transaction Management** - ACID compliant
✅ **Stock Tracking** - Automatic deduction
✅ **Credit Management** - Udhaar tracking

## 🎯 Key Features Ready

- **POS Checkout**: Multi-item sales with different payment methods
- **Inventory**: Stock management with low stock alerts
- **Credit Tracking**: Track customer credit with payment history
- **Dashboard**: Real-time analytics and KPIs
- **Customer Management**: Customer profiles with purchase history

## ⚡ Next Steps

1. **Explore the API**: Use Swagger UI or Postman
2. **Create Test Data**: Add products, customers, make sales
3. **Integrate Frontend**: Connect your React app to the API
4. **Production Setup**: Configure PostgreSQL for production

## 🆘 Common Issues

### Port 8080 in use?
```bash
# Kill the process
lsof -ti:8080 | xargs kill -9

# Or change port in application-dev.properties
server.port=8081
```

### Java version wrong?
```bash
# Check version
java -version  # Should show 17.x

# Set Java 17
export JAVA_HOME="/opt/homebrew/opt/openjdk@17"
export PATH="$JAVA_HOME/bin:$PATH"
```

### Build fails?
```bash
# Clean rebuild
mvn clean install -U
```

## 📞 Need Help?

Check the detailed guides:
- [SETUP_GUIDE.md](SETUP_GUIDE.md) - Complete API examples
- [README.md](README.md) - Full documentation
- Swagger UI - Interactive API documentation

---

**You're all set! 🎉**

The backend is production-ready. Start building your POS application!
