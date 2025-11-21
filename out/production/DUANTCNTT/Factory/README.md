# Factory Method Pattern Demo

Dự án Java đơn giản minh họa Factory Method Pattern.

## Cấu trúc dự án

### 1. Product (Shape.java)

- Interface định nghĩa các phương thức chung cho các đối tượng được tạo

### 2. Concrete Products

- **Circle.java**: Triển khai cụ thể của Shape - hình tròn
- **Rectangle.java**: Triển khai cụ thể của Shape - hình chữ nhật
- **Square.java**: Triển khai cụ thể của Shape - hình vuông

### 3. Creator (ShapeFactory.java)

- Lớp factory chứa Factory Method `createShape()`
- Phương thức này quyết định đối tượng nào sẽ được tạo dựa trên tham số

### 4. Main.java

- Chương trình demo sử dụng Factory Method Pattern

## Cách chạy bằng dòng lệnh

### Windows (Command Prompt hoặc PowerShell):

```bash
# Di chuyển vào thư mục dự án
cd D:\SchoolProject\DUANTCNTT\FactoryMethodPartern

# Tạo thư mục bin (nếu chưa có)
mkdir bin

# Biên dịch các file Java vào thư mục bin
javac -d bin *.java

# Chạy chương trình
java -cp bin Main
```

### Git Bash hoặc Linux/Mac:

```bash
# Di chuyển vào thư mục dự án
cd /d/SchoolProject/DUANTCNTT/FactoryMethodPartern

# Tạo thư mục bin
mkdir -p bin

# Biên dịch các file Java vào thư mục bin
javac -d bin *.java

# Chạy chương trình
java -cp bin Main
```

## Kết quả mong đợi

```
=== Demo Factory Method Pattern ===

Shape 1: Vẽ hình tròn
Shape 2: Vẽ hình chữ nhật
Shape 3: Vẽ hình vuông

=== Kết thúc demo ===
```

## Factory Method Pattern

Factory Method Pattern là một design pattern thuộc nhóm Creational Patterns, cho phép:

- Tách biệt logic tạo đối tượng khỏi code sử dụng
- Dễ dàng mở rộng thêm các loại sản phẩm mới
- Tuân thủ nguyên tắc Open/Closed Principle

## Ưu điểm

- Giảm sự phụ thuộc giữa các lớp
- Dễ dàng thêm loại sản phẩm mới mà không cần sửa code hiện có
- Code dễ bảo trì và mở rộng
