# AI_EVIDENCE.md — Test Plan (Y2) & Minh chứng 5 Giai đoạn AI (Y6)

## Phần 1: Test Plan Ngắn gọn (Y2)
- **Phạm vi kiểm thử:** `AuthService`, `PackageService`, `SpaBillService` (JUnit 5); `LoginServlet`, `RegisterServlet`, `LogoutServlet`, `PackageServlet` (TestNG + Mockito); Luồng E2E `login.jsp`, `register.jsp`, `packages.jsp` (Selenium POM). Mục tiêu là phát hiện sai lệch về xác thực, quyền ghi, cập nhật gói và số tiền khách phải trả.
- **Môi trường:** Windows 11, JDK 27, Maven 3.10, đích Java 17, Tomcat 10.1.34, Chrome 159 headless. CI dùng Temurin 17. Reset DataStore trước mỗi ca Service/Servlet. UI dùng phiên riêng, tên và mã sinh từ UUID, dùng chung AppServer trong một lượt.
- **Tiêu chí hoàn thành:** ≥ 28 ca, đủ từng nhóm, có báo cáo và ảnh UI. Pass khi mọi kiểm tra khớp BUSINESS_RULES.md, Fail khi sai ít nhất một kết quả. Lỗi môi trường phải xử lý rồi chạy lại. Mục tiêu CI xanh chưa đạt do 3 lỗi nghiệp vụ. Xem [bảng bảo vệ](BAO_VE.md) và [đề xuất sửa](BUG_REPORT.md).

---

## Phần 2: Minh chứng 5 Giai đoạn Sử dụng AI (Y6)

### Giai đoạn 1: Phân tích `BUSINESS_RULES.md` & Thiết kế Test Case
- **Prompt đã dùng:** “Sử dụng Gen AI + kỹ thuật RAG (nạp BUSINESS_RULES.md làm ngữ cảnh) để thiết kế Test Case”
- **Kết quả AI & Hiệu chỉnh của sinh viên:** Codex đọc README và truy xuất các mục AUTH, PKG, SPA từ tài liệu cục bộ. Chọn phân vùng tài khoản active, sai mật khẩu, bị khóa và biên 5/6/32/33 ký tự. Dùng đặc tả làm chuẩn kể cả khi code cho kết quả khác. Các quyết định dưới đây là của AI trong phiên làm bài, chưa có xác nhận cá nhân của sinh viên.

### Giai đoạn 2: Sinh code JUnit 5 (Service & Biên)
- **Prompt đã dùng:** “Viết Unit Test cho cả 3 class AuthService, PackageService, SpaBillService”
- **Kết quả AI & Hiệu chỉnh của sinh viên:** 33 ca với ID trùng phương thức. Đối chiếu stack trace TC_JU_28 cho thấy expected 540000 nhưng actual 459000. Bổ sung đối chứng tại đúng ngưỡng và trên trần để phân biệt lỗi điều kiện với lỗi tính mức giảm.

### Giai đoạn 3: Sinh code TestNG + Mockito (Servlet & `smoke`)
- **Prompt đã dùng:** “ghi rõ kết hợp các chức năng nào để test cùng nhau”
- **Kết quả AI & Hiệu chỉnh của sinh viên:** 9 ca dùng Mockito proxy cho bốn interface, chạy Servlet với Service thật. Chọn 4 ca smoke gồm mở form, đăng nhập và tạo phiên, đăng xuất và hủy phiên, đăng ký và kiểm tra lưu. Khi review, giữ kiểm tra dữ liệu sau POST để phát hiện xóa trái phép kể cả khi có redirect.

### Giai đoạn 4: Sinh code Selenium POM + Screenshot/ExtentReport
- **Prompt đã dùng:** “Áp dụng mô hình Page Object Model (POM) (pages/ và tests/).”
- **Kết quả AI & Hiệu chỉnh của sinh viên:** Tách locator khỏi assertion. NoSuchElementException tại #code dù ảnh đã hiện form dẫn đến quyết định chờ tối đa 5 giây. Khi exec:java trả 503 do ClassNotFoundException JspServlet, gọi AppServer.createAndStart(0) trong JVM test. Chọn một provider JUnit cho UI vì TestNG ghi đè kết quả bằng 0 ca. Lưu ảnh trong @AfterEach trước khi quit. Lượt CI 50269211640 gặp StaleElementReferenceException tại TC_SE_07 khi DOM cũ bị thay thế. Sau review, dùng WebDriverWait và stalenessOf cho nút submit trước khi đọc trang mới, giữ nguyên assertion tên Maxi.

### Giai đoạn 5: Đối soát Bug thực tế & Hoàn thiện CI/CD
- **Các bug phát hiện được (Fail đúng theo `BUSINESS_RULES.md`):** Theo yêu cầu “Tự động chạy test khi push / pull_request”, Codex sinh [tests.yml](.github/workflows/tests.yml). Matrix tách bốn lượt, workflow_dispatch cho phép chỉ chạy smoke. Review chọn fail-fast=false để chạy đủ và always() để tải báo cáo khi lỗi. Giữ mã thoát Maven để CI phản ánh lỗi thực.
  1. BUG-01 · TC_JU_28 xét subtotal thay cho afterGroup, giảm thừa 81.000 đồng.
  2. BUG-02 · TC_NG_08 xóa PK-001 dù chưa đăng nhập do thiếu kiểm tra phiên.
  3. BUG-03 · TC_SE_07 gửi packageId thay cho id nên không cập nhật tên gói.
