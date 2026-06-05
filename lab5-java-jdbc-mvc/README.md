# Lab 5 - Java Swing JDBC MVC

Project Maven Java 17 cài đặt Lab 5 theo mô hình MVC cho Java Swing + JDBC.

## 1. Chuẩn bị MySQL

Mở terminal tại thư mục project:

```bash
cd lab5-java-jdbc-mvc
```

Chạy các file schema và seed:

```bash
mysql -u root -p < db/qlsp_schema.sql
mysql -u root -p < db/qlsp_seed.sql
mysql -u root -p < db/qlkb_schema.sql
mysql -u root -p < db/qlkb_seed.sql
```

Nếu MySQL root không có password, có thể bỏ `-p`:

```bash
mysql -u root < db/qlsp_schema.sql
mysql -u root < db/qlsp_seed.sql
mysql -u root < db/qlkb_schema.sql
mysql -u root < db/qlkb_seed.sql
```

## 2. Sửa cấu hình kết nối

Thông tin kết nối nằm trong:

- `src/main/resources/db-qlsp.properties`
- `src/main/resources/db-qlkb.properties`

Mặc định:

```properties
db.user=root
db.password=
```

Nếu MySQL của bạn có password, sửa `db.password` trong cả hai file.

## 3. Chạy chương trình

```bash
mvn clean compile exec:java
```

`Main.java` mở `MainMenuView`, từ menu có thể chạy:

1. Câu 1 - Đăng nhập / Đăng ký
2. Câu 2 - Thêm bệnh nhân
3. Câu 2 - Đặt lịch khám
4. Câu 2 - Khám bệnh
5. Câu 2 - Thanh toán khám bệnh
6. Câu 3 - Quản lý sản phẩm MVC

## 4. Cấu trúc MVC

- `model/entity`: entity/data object.
- `model`: thao tác CSDL bằng JDBC, dùng `PreparedStatement` và `try-with-resources`.
- `view`: JFrame Swing, chỉ dựng giao diện, hiển thị dữ liệu và lấy input.
- `controller`: gắn sự kiện, validate luồng xử lý, gọi model và cập nhật view.
- `config`: đọc file properties và tạo connection.
- `db`: file SQL tạo schema và dữ liệu mẫu.

## 5. Dữ liệu mẫu

`qlsp_seed.sql` có tài khoản mẫu:

- `admin` / `123`
- `user1` / `12345`

`qlkb_seed.sql` có bác sĩ, dịch vụ, bệnh nhân và lịch khám mẫu dùng `CURDATE()` để dễ test trong ngày chạy seed.
