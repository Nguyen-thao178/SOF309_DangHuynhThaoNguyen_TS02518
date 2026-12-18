# Báo cáo lỗi Pet Spa Mini

Các đoạn sửa dưới đây chỉ là đề xuất. Chạy lại đúng ID sau khi DEV sửa và giữ nguyên kết quả mong đợi theo BUSINESS_RULES.md.

## BUG-01 — PAW15 giảm thừa 81.000 đồng

- Loại kiểm thử JUnit 5, TC_JU_28, BR-SPA-03.
- Địa chỉ [SpaBillService.java dòng 48](src/main/java/com/demo/service/SpaBillService.java#L48).
- Với 300.000 × 2, tổng sau giảm nhóm còn 540.000 đồng, dưới ngưỡng 600.000 đồng. Hàm xét subtotal nên vẫn trừ 15%, trả 459.000 đồng.
- Đề xuất thay điều kiện trong nhánh PAW15. Kiểm tra lại cả TC_JU_29 tại đúng ngưỡng.

```java
if (afterGroup >= MIN_AFTER_GROUP_FOR_PAW15) {
    memberDiscount = Math.min(afterGroup * 0.15, MAX_PAW15_DISCOUNT);
}
```

## BUG-02 — Khách chưa đăng nhập xóa được gói

- Loại kiểm thử TestNG Servlet, TC_NG_08, BR-PKG-01.
- Địa chỉ [PackageServlet.java dòng 46](src/main/java/com/demo/servlet/PackageServlet.java#L46).
- Mock session null, action delete, id 1. Sau POST, findById(1) trả null. doPost thiếu bước kiểm tra phiên trước khi ghi dữ liệu. Nhánh thêm và sửa cũng dùng chung điểm vào này.
- Đề xuất đặt đoạn sau ngay đầu doPost. Chạy lại và kiểm tra cả dữ liệu lẫn redirect.

```java
if (!isAuthenticated(req)) {
    resp.sendRedirect(req.getContextPath() + "/login");
    return;
}
```

## BUG-03 — Sửa gói bị xử lý như thêm mới

- Loại kiểm thử Selenium E2E, TC_SE_07, BR-PKG-07.
- Địa chỉ [packages.jsp dòng 53](src/main/webapp/WEB-INF/views/packages.jsp#L53) và [PackageServlet.doPost](src/main/java/com/demo/servlet/PackageServlet.java#L46).
- Sửa Mini thành Maxi, giữ mã. JavaScript nạp đúng ID nhưng form gửi packageId trong khi Servlet đọc id. Nhánh thêm mới báo mã trùng, tên vẫn là Mini. Xem `target/screenshots/TC_SE_07.png`.
- Đề xuất đồng bộ tên trường, giữ id DOM để JavaScript tiếp tục nạp đúng bản ghi. Kiểm tra lại tên, ID và số dòng.

```html
<input type="hidden" id="package-id" name="id" value=""/>
```
