# Singleton Pattern với JDBCSingleton

Ví dụ Java minh họa cách xây dựng Singleton cho kết nối JDBC (Double-Checked Locking + Lazy Initialization).

## Cấu trúc
- `JDBCSingleton`: quản lý duy nhất một kết nối JDBC.
- `Main`: chương trình demo, gọi Singleton nhiều lần để kiểm chứng chỉ tạo một instance.

## Cách chạy
```bash
cd D:\SchoolProject\DUANTCNTT\Singleton
javac *.java
java Main
```

> Mặc định ví dụ sử dụng URL MySQL (`jdbc:mysql://localhost:3306/demo`). Nếu không có DB thực, chương trình sẽ in thông báo mô phỏng khi `executeSampleQuery` được gọi.

## Kết quả sample
```
Cùng một instance? true
[DEMO] Không có kết nối thật. In ra câu lệnh: SELECT * FROM users LIMIT 5
[DEMO] Không có kết nối thật. In ra câu lệnh: UPDATE users SET status = 'ACTIVE' WHERE id = 1
Đã đóng kết nối JDBC.
```

## Tùy chỉnh
- Sửa các hằng `URL`, `USER`, `PASSWORD` trong `JDBCSingleton` để phù hợp với cơ sở dữ liệu của bạn.
- Nếu bạn đã thêm driver JDBC tương ứng (MySQL, PostgreSQL, ...), `executeSampleQuery` sẽ thật sự thực thi câu lệnh.
