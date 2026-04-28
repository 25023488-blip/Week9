# Bài 2: Code Quality - Checkstyle

## 1. Checkstyle
- **Tiêu chuẩn:** Google Java Style.

## 2. Chiến lược quan sát hệ thống (Logging)
Sử dụng SLF4J cùng Logback để ghi lại các điểm dữ liệu quan trọng:
- **DEBUG:** Ghi lại tham số đầu vào của các giao dịch quan trọng để hỗ trợ gỡ lỗi.
- **INFO:** Ghi lại các sự kiện thành công (Nạp/Rút tiền) để đối soát dữ liệu.
- **WARN:** Cảnh báo các thao tác người dùng không hợp lệ (Số tiền âm).
- **ERROR:** Báo động lỗi nghiệp vụ nghiêm trọng (Rút tiền vượt số dư).
