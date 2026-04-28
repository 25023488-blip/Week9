# Bài 4: Kiểm thử đa hệ điều hành với Matrix Strategy

## 1. Mục tiêu
Tích hợp các module BankSystem và Logging vào một quy trình CI/CD hoàn chỉnh, đảm bảo code luôn được kiểm tra tự động trên nhiều môi trường (Windows, Ubuntu, macOS).

## 2. Kết quả kiểm thử CI/CD
- **Giai đoạn lỗi (Failure):** Như đã minh chứng trong ảnh báo cáo, khi có lỗi logic hoặc lỗi test, GitHub Actions sẽ ngăn chặn việc đóng gói (package) và báo lỗi chi tiết qua log.
  ![img.png](img.png)
- **Giai đoạn thành công (Success):** Sau khi sửa lỗi logic và cập nhật Unit Test, workflow đã chuyển sang màu xanh, cho phép xuất bản tệp `.jar` thông qua Artifacts.

## 3. Khả năng tương thích
Hệ thống đã được kiểm tra và chạy ổn định trên:
- **Ubuntu:** Môi trường server phổ biến.
- **Windows/macOS:** Môi trường phát triển của lập trình viên.