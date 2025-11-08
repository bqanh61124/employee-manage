# Employee Management System

## Cấu trúc dự án

### **1. Controller Layer** (`controller/`)

- **EmployeeController**: Xử lý các HTTP request, mapping URL và trả về view
- Chịu trách nhiệm nhận request từ client và gọi service layer

### **2. Service & Repository Layer**

#### **Service** (`service/`)

- **EmployeeService**: Chứa business logic, xử lý dữ liệu trước khi trả về controller
- Chuyển đổi giữa Entity và Model objects
- Gọi repository layer để thao tác dữ liệu

#### **Repository** (`repository/`)

- **EmployeeRepository**: Interface định nghĩa contract cho data access

### **3. Object Layer**

#### **Model** (`model/`)

- **Employee**: Class đại diện cho business object, được sử dụng trong controller và service
- Chứa các thuộc tính cơ bản: id, name, email, phoneNumber, dob

#### **Entity** (`entity/`)

- **EmployeeEntity**: Class đại diện cho database table structure
- Chứa thêm trường metadata: createdAt

### **4. Utils** (`utils/`)

- **Mapper**: Chuyển đổi giữa Entity và Model
- **ValidationUtils**: Các method validation cho dữ liệu input (sẵn sàng cho tương lai)
- **Constants**: Chứa các hằng số được sử dụng trong toàn bộ ứng dụng

## **Các tính năng hiện tại**

### **Core Operations**

- ✅ **List**: Liệt kê tất cả employees từ database
- ✅ **Add**: Thêm employee mới vào database

### **Data Structure**

- ✅ **Database storage**: Sử dụng MySQL
- ✅ **Auto ID generation**: Database tự động tạo ID cho employee mới

### **Database Features**

- ✅ **MySQL Database**: Sử dụng MySQL 8.0 làm database chính
- ✅ **Docker Integration**: Database chạy trên Docker container

## **Hướng dẫn sử dụng**

### **Prerequisites**

- **Docker & Docker Compose**: Để chạy MySQL database
- **Java 24**: Runtime environment
- **Maven**: Build tool

### **Khởi động Database**

```bash
# Khởi động MySQL database
docker-compose up -d

# Kiểm tra trạng thái
docker-compose ps

# Xem logs
docker-compose logs mysql-db
```

### **Chạy ứng dụng**

```bash
mvn spring-boot:run
# hoặc sử dụng Maven Wrapper
.\mvnw.cmd spring-boot:run
```

### **Truy cập**

- **Danh sách employees**: `http://localhost:8080/list-employee`
- **Thêm employee**: `http://localhost:8080/add-employee`

### **Database Configuration**

Ứng dụng đã được cấu hình để kết nối với MySQL database:

- **Host**: localhost:3306
- **Database**: empmanage
  **Lưu ý**: Đảm bảo MySQL container đang chạy trước khi khởi động ứng dụng.

## **Kế hoạch phát triển tương lai**

### **Phase 1: Hoàn thành logic CURD** : 3 ngày (từ 18/8 đến 21/8)

- [ ] Update employee
- [ ] Delete employee

### **Phase 2: Advanced Features**: 5 ngày (từ 21/8 đến 26/8)

- [ ] Pagination cho danh sách lớn
- [ ] Search và filter nâng cao

### **Phase 3: Hoàn thành tạo RestAPI**: 4 ngày (từ 26/8 đến 30/8)

- [ ] @RestController
- [ ] JSON responses
- [ ] HTTP status codes
- [ ] Exception handling

## **Công nghệ sử dụng**

- **Backend**: Spring Boot 3.5.4, Java 24
- **Database**: MySQL 8.0 với Docker
- **ORM**: JPA/Hibernate
- **Container**: Docker & Docker Compose
- **View**: JSP với JSTL
- **UI Framework**: Bootstrap 5.1.3
- **Build Tool**: Maven
- **Architecture**: MVC Pattern với Repository Pattern

## **Update log**

- **22/08 AnhBQ**: update feature
- **24/08 HungNX**: delete feature
- **24/08 AnhBQ**: log4j logging
- **25/08 AnhBQ**: feature: Pagination and Search by name
- **27/08 AnhBQ**: create RestAPI for get all employee, get employee by id and add employee


