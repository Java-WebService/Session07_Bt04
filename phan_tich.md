# PHÂN TÍCH - SO SÁNH CHIẾN LƯỢC XỬ LÝ NGOẠI LỆ

## 1. Đề xuất & So sánh

Dưới đây là bảng phân tích chi tiết giữa hai công cụ `@RestControllerAdvice` và `@AfterThrowing`:

| Tiêu chí | `@RestControllerAdvice` | `@AfterThrowing` (Spring AOP) |
| :--- | :--- | :--- |
| **Phạm vi hoạt động** | Hoạt động ở tầng Web/Controller. Đánh chặn các exception sau khi chúng thoát khỏi tầng Controller để chuẩn bị trả về client. | Hoạt động ở bất kỳ tầng nào được cấu hình Pointcut (thường là Service hoặc Repository). Đánh chặn ngay khi exception vừa được ném ra từ phương thức. |
| **Khả năng can thiệp đổi cấu trúc JSON trả về** | **Mạnh mẽ (Chuyên dụng):** Có thể can thiệp hoàn toàn vào HTTP Response Body, sửa đổi cấu trúc JSON trả về client thông qua `ResponseEntity` hoặc trực tiếp định nghĩa Object response. | **Không thể:** Chỉ có thể can thiệp sau khi lỗi xảy ra để thực hiện hành động phụ (như logging), sau đó exception vẫn tự động được ném tiếp (propagate) lên trên, không thay đổi được kết quả HTTP trả về client. |
| **Khả năng ghi Log ngầm** | **Hạn chế:** Có thể ghi log được, nhưng do hoạt động ở tầng Controller nên khó lấy được các thông tin chi tiết nội bộ của Service (như tham số đầu vào cụ thể của Service, trạng thái transaction, context xử lý sâu hơn). | **Mạnh mẽ (Chuyên dụng):** Hoạt động như một chéo-cắt (cross-cutting concern) thực thụ. Cho phép lấy đầy đủ thông tin về JoinPoint: class name, method name, danh sách tham số đầu vào, stack trace cụ thể và ghi log ngầm hoàn toàn mà không cần sửa code nghiệp vụ. |

## 2. Lựa chọn

Dựa trên bảng phân tích ở trên, chúng ta kết hợp cả hai giải pháp để đạt được mục tiêu tối ưu:
- **Công cụ làm HTTP Response:** Sử dụng `@RestControllerAdvice` ở tầng Web để tập trung gom tất cả các Exception, định dạng lại cấu trúc JSON chuẩn (`{"status": 404, "message": "Không tìm thấy"}`) và ẩn đi toàn bộ chi tiết StackTrace khỏi client để bảo mật mã nguồn.
- **Công cụ làm Audit Log / System Debug Log:** Sử dụng `@AfterThrowing` ở tầng Service để ghi nhận chi tiết StackTrace và thông số nghiệp vụ khi có lỗi phát sinh vào file log, giúp đội ngũ kỹ thuật debug dễ dàng mà không làm ảnh hưởng đến hiệu năng hay làm ô nhiễm (clutter) code nghiệp vụ bằng các block `try-catch` lồng nhau.
