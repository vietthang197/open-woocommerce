# Open WooCommerce

Nền tảng e-commerce hiện đại với các tính năng giống WooCommerce, được xây dựng bằng Spring Modulith architecture (modular monolith).

## 📋 Mô Tả

Open WooCommerce là một nền tảng e-commerce hoàn chỉnh được phát triển với Spring Boot 3.5 và Java 17. Dự án sử dụng kiến trúc modular monolith với Spring Modulith để đảm bảo mã nguồn có thể bảo trì và mở rộng dễ dàng.

## 🚀 Technology Stack

### Backend
- **Java 17 LTS**
- **Spring Boot 3.5.7**
- **Spring Modulith 1.2+** - Modular monolith architecture
- **Spring Data JPA** - ORM và database layer
- **Spring Security 6.x** - Authentication & Authorization
- **PostgreSQL 18** - Relational database
- **Flyway** - Database migrations
- **Redis 7.x** - Caching và sessions
- **Lombok** - Giảm boilerplate code
- **MapStruct** - DTO mapping

### Frontend
- **HTMX 1.9+** - 14KB, minimal JavaScript
- **Thymeleaf 3.1+** - Server-side templates
- **Alpine.js 3.x** - 15KB client-side interactivity
- **Tailwind CSS 3.x** - Mobile-first responsive design

### Tools
- **SpringDoc OpenAPI 2.x** - API documentation
- **JUnit 5 + Mockito** - Testing
- **Testcontainers** - Integration tests

## 📁 Cấu Trúc Dự Án

```
src/main/java/com/auroraarcinteractive/openwoocommerce/
├── common/              # Module chung (events, DTOs, exceptions, utilities)
│   ├── config/         # Configuration classes
│   ├── domain/         # User, Role entities
│   ├── events/         # Application events
│   ├── exceptions/     # Custom exceptions
│   ├── repository/     # User, Role repositories
│   └── security/       # Security components
├── product/            # Product management module
│   ├── api/           # Controllers (REST + Thymeleaf)
│   ├── domain/        # Product entities
│   ├── dto/           # Data Transfer Objects
│   ├── mapper/        # MapStruct mappers
│   ├── repository/    # Repositories
│   └── service/       # Business logic
└── ...
```

## 🏗️ Module Structure

Dự án được tổ chức thành các module độc lập:

1. **Common** - Utilities, events, exceptions chung
2. **Product** - Quản lý sản phẩm (✅ Hoàn thành)
3. **Category** - Quản lý danh mục phân cấp
4. **Customer** - Quản lý khách hàng
5. **Inventory** - Theo dõi tồn kho
6. **Order** - Xử lý đơn hàng
7. **Payment** - Tích hợp thanh toán
8. **Shipping** - Quản lý vận chuyển
9. **Analytics** - Dashboard và báo cáo
10. **Marketing** - Khuyến mãi, coupons

## 🔧 Cài Đặt và Chạy

### Yêu cầu
- Java 17+
- Maven 3.6+
- Docker & Docker Compose (cho PostgreSQL và Redis)

### Setup

1. **Clone repository**
```bash
git clone <repository-url>
cd open-woocommerce
```

2. **Chạy Docker Compose để khởi động PostgreSQL và Redis**
```bash
docker-compose up -d
```

3. **Build và chạy ứng dụng**
```bash
./mvnw clean install
./mvnw spring-boot:run
```

Hoặc trên Windows:
```cmd
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

4. **Truy cập ứng dụng**
- Web UI: http://localhost:8080
- API Documentation: http://localhost:8080/swagger-ui.html
- Login: admin / admin

## 💾 Database

Dự án sử dụng PostgreSQL với schema-per-module approach:

```sql
CREATE SCHEMA product;
CREATE SCHEMA "order";
CREATE SCHEMA customer;
-- ...
```

Flyway sẽ tự động chạy migrations khi khởi động ứng dụng.

### Schema
- **public** - Users, roles, shared entities
- **product** - Products, categories, images, attributes, variations
- **order** - Orders, order items, order notes
- **customer** - Customer profiles, addresses
- **inventory** - Stock tracking, inventory history
- **payment** - Payment transactions
- **shipping** - Shipping zones, methods
- **analytics** - Reports, metrics
- **marketing** - Coupons, campaigns

## 🔐 Security

- Form-based authentication
- Role-based access control (ADMIN, SHOP_MANAGER, CUSTOMER)
- BCrypt password hashing
- Session management với Redis

## 📡 API Endpoints

### Products API
```
GET    /admin/products/api      - List products
POST   /admin/products/api      - Create product
GET    /admin/products/api/{id} - Get product by ID
PUT    /admin/products/api/{id} - Update product
DELETE /admin/products/api/{id} - Delete product
```

## 🎨 Frontend

### Mobile-First Design
Tất cả templates sử dụng Tailwind CSS với mobile-first approach:
- Responsive grid layouts
- Touch-friendly buttons (min 44x44px)
- Bottom navigation cho mobile
- Hidden sidebar trên mobile

### HTMX Integration
Sử dụng HTMX cho:
- Dynamic content loading
- Form submissions
- Inline editing
- Real-time updates

## 🧪 Testing

```bash
# Chạy tất cả tests
./mvnw test

# Chạy với coverage
./mvnw test jacoco:report
```

## 📝 Features Đã Hoàn Thành

- ✅ Product management (CRUD)
- ✅ Category management với cấu trúc phân cấp
- ✅ Product images, attributes, variations
- ✅ User authentication & authorization
- ✅ Admin dashboard
- ✅ Mobile-first responsive UI
- ✅ Flyway database migrations

## 🚧 Roadmap

- [ ] Order management workflow
- [ ] Customer management
- [ ] Inventory tracking với events
- [ ] Payment gateway integration (Stripe, PayPal)
- [ ] Shipping zones và methods
- [ ] Analytics dashboard
- [ ] Marketing campaigns & coupons
- [ ] Email notifications
- [ ] File upload handling
- [ ] Export/Import products (CSV)

## 📄 License

[MIT License](LICENSE)

## 👥 Contributing

Contributions are welcome! Vui lòng đọc [CONTRIBUTING.md](CONTRIBUTING.md) để biết chi tiết.

## 📞 Contact

- Email: info@auroraarcinteractive.com
- Website: https://auroraarcinteractive.com




