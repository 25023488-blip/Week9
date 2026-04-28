# Bài 1: Quản lý Dependency với Maven

## A. Nâng cấp hệ thống Logging (Logback 1.4.11)
- **Giải pháp:** Thay thế toàn bộ lệnh `System.out.println()` thủ công bằng thư viện **Logback Classic**.
- **Lý do:** - Hỗ trợ **Structured Logging**: Log hiển thị đầy đủ thời gian, cấp độ (INFO/ERROR), và tên class.
    - Dễ dàng quản lý và lọc log trong môi trường thực tế.
- **Tệp cấu hình:** Đã tạo `src/main/resources/logback.xml`.

## B. Tích hợp Hibernate Core 6.2.0.Final
- **Giải pháp:** Bổ sung dependency Hibernate Core phiên bản 6.2.0.Final vào `pom.xml`.
- **Xử lý xung đột:** - Cập nhật cấu hình Maven Compiler tương thích với **JDK 25** để đảm bảo hỗ trợ đầy đủ các thư viện Jakarta EE mà Hibernate 6 yêu cầu.
    - Đảm bảo các thư viện phụ thuộc (transitive dependencies) không gây lỗi chồng chéo.

## C. Chuyển đổi công cụ kiểm thử (JUnit Jupiter 5.9.2)
- **Giải pháp:** Chuyển đổi hoàn toàn sang **JUnit 5**, loại bỏ JUnit 4 cũ.
- **Thực hiện:**
    - Sử dụng các Annotation mới: `@Test` từ package `org.junit.jupiter.api`.
    - Cấu hình `maven-surefire-plugin` phiên bản `3.0.0` để Maven nhận diện đúng test engine mới.

---

## Kết quả thực thi
Dự án đã được kiểm tra và đạt trạng thái **BUILD SUCCESS**.

