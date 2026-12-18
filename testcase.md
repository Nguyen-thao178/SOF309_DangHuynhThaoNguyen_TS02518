# Danh sách Test Case — Pet Spa Mini (SOF309)

## 1. Bảng tổng hợp
| Bộ kiểm thử | Số lượng yêu cầu | Số lượng thực hiện | Ghi chú |
| :--- | :---: | :---: | :--- |
| JUnit 5 (`com.demo.junit`) | ≥ 12 | 33 | 32 Pass, 1 Fail · Service & Phân vùng/Giá trị biên |
| TestNG (`com.demo.testng`) | ≥ 8 (≥ 3 `smoke`) | 9 | 8 Pass, 1 Fail · 4 smoke · Servlet + Mockito |
| Selenium POM (`com.demo.selenium`) | ≥ 8 | 8 | 7 Pass, 1 Fail · E2E UI + Screenshot |
| **Tổng cộng** | **≥ 28** | **50** | 47 Pass, 3 Fail |

---

## 2. JUnit 5 Test Cases (`AuthService`, `PackageService`, `SpaBillService`)
| ID | Tên Test Case | Điều kiện / Input | Expected Result | Actual Result | Trạng thái |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC_JU_01 | Đăng nhập AUTH-01 |  admin / Admin123, có khoảng trắng quanh tên | ADMIN | ADMIN | Pass |
| TC_JU_02 | Sai mật khẩu AUTH-01 | staff / abc | null | null | Pass |
| TC_JU_03 | Bị khóa AUTH-01 | locked / Locked123 | IllegalStateException đúng thông báo khóa | IllegalStateException đúng thông báo khóa | Pass |
| TC_JU_04 | Mật khẩu AUTH-02 | a1234 (5 ký tự) | false | false | Pass |
| TC_JU_05 | Mật khẩu AUTH-02 | a12345 (6 ký tự) | true | true | Pass |
| TC_JU_06 | Mật khẩu AUTH-02 | aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1 (32 ký tự) | true | true | Pass |
| TC_JU_07 | Mật khẩu AUTH-02 | aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1 (33 ký tự) | false | false | Pass |
| TC_JU_08 | Mật khẩu AUTH-02 | ab cd1 (6 ký tự) | false | false | Pass |
| TC_JU_09 | Mật khẩu AUTH-02 | abcdef (6 ký tự) | false | false | Pass |
| TC_JU_10 | Đăng ký AUTH-03 | neo / n@a.vn / Abc123 khớp | USER active, đăng nhập được | USER active, đăng nhập được | Pass |
| TC_JU_11 | Trùng email AUTH-03 | neo / admin@petspa.vn / Abc123 khớp | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_12 | Tạo gói PKG-02/04/05 | " abc ", Spa, 20000000 đ, 100 suất, Cat | ABC lưu 100 suất | ABC lưu 100 suất | Pass |
| TC_JU_13 | Tạo gói PKG-02/04/05 | "ABC", Spa, 1 đ, 0 suất, Cat | ABC lưu 0 suất | ABC lưu 0 suất | Pass |
| TC_JU_14 | Tạo gói PKG-02/04/05 | "pk-001", Spa, 1 đ, 1 suất, Cat | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_15 | Tạo gói PKG-02/04/05 | "AB", Spa, 1 đ, 1 suất, Cat | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_16 | Tạo gói PKG-02/04/05 | "ABC", Spa, 0 đ, 1 suất, Cat | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_17 | Tạo gói PKG-02/04/05 | "ABC", Spa, 20000001 đ, 1 suất, Cat | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_18 | Tạo gói PKG-02/04/05 | "ABC", Spa, 1 đ, -1 suất, Cat | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_19 | Tạo gói PKG-02/04/05 | "ABC", Spa, 1 đ, 101 suất, Cat | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_20 | Tìm loại PKG-07 | mÈo | 2 gói | 2 gói | Pass |
| TC_JU_21 | Hóa đơn SPA-01–04 | 100000, 0, null | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_22 | Hóa đơn SPA-01–04 | 100000, 21, null | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_23 | Hóa đơn SPA-01–04 | 0, 1, null | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_24 | Hóa đơn SPA-01–04 | 100000, 2, null | 180000 đ | 180000 đ | Pass |
| TC_JU_25 | Hóa đơn SPA-01–04 | 100000, 4, null | 360000 đ | 360000 đ | Pass |
| TC_JU_26 | Hóa đơn SPA-01–04 | 100000, 5, null | 425000 đ | 425000 đ | Pass |
| TC_JU_27 | Hóa đơn SPA-01–04 | 100000, 20, null | 1700000 đ | 1700000 đ | Pass |
| TC_JU_28 | Hóa đơn SPA-01–04 | 300000, 2, "PAW15" | 540000 đ | 459000 đ · BUG-01 | Fail |
| TC_JU_29 | Hóa đơn SPA-01–04 | 600000, 1, " paw15 " | 510000 đ | 510000 đ | Pass |
| TC_JU_30 | Hóa đơn SPA-01–04 | 3000000, 1, "PAW15" | 2700000 đ | 2700000 đ | Pass |
| TC_JU_31 | Hóa đơn SPA-01–04 | 3000000, 1, "VIPPET25" | 2400000 đ | 2400000 đ | Pass |
| TC_JU_32 | Hóa đơn SPA-01–04 | 100001, 1, "VIPPET25" | 75001 đ | 75001 đ | Pass |
| TC_JU_33 | Hóa đơn SPA-01–04 | 100000, 1, "BAD" | IllegalArgumentException | IllegalArgumentException | Pass |

---

## 3. TestNG Test Cases (`LoginServlet`, `RegisterServlet`, `LogoutServlet`, `PackageServlet`)
| ID | Group | Tên Test Case | Điều kiện / Mock | Expected Result | Actual Result | Trạng thái |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| TC_NG_01 | `smoke`, `regression` | GET login + hiển thị form | Không session | Forward login.jsp | Forward login.jsp | Pass |
| TC_NG_02 | `smoke`, `regression` | POST login + tạo phiên | admin / Admin123 | Lưu currentUser admin và redirect /packages | Lưu currentUser admin và redirect /packages | Pass |
| TC_NG_03 | `smoke`, `regression` | GET logout + kết thúc phiên | Có session | Invalidate và redirect /login | Invalidate và redirect /login | Pass |
| TC_NG_04 | `smoke`, `regression` | POST register + tra cứu kho | neo / neo@test.vn / Test123 khớp | Có neo, redirect /login?registered=true | Có neo, redirect /login?registered=true | Pass |
| TC_NG_05 | `regression` | POST register + xác nhận | neo / neo@test.vn / Test123 khác Test456 | error, forward register.jsp, không lưu | error, forward register.jsp, không lưu | Pass |
| TC_NG_06 | `regression` | POST login + khóa | locked / Locked123 | error báo khóa và forward login.jsp | error báo khóa và forward login.jsp | Pass |
| TC_NG_07 | `regression` | GET packages + phân quyền | Session thiếu currentUser | Redirect /login | Redirect /login | Pass |
| TC_NG_08 | `regression` | POST packages + chặn xóa | Không session, delete id=1 | Giữ PK-001 và redirect /login | PK-001 bị xóa · BUG-02 | Fail |
| TC_NG_09 | `regression` | GET packages + tìm kiếm | currentUser staff, keyword pk-005 | Một gói PK-005 và forward packages.jsp | Một gói PK-005 và forward packages.jsp | Pass |

---

## 4. Selenium POM Test Cases (`login.jsp`, `register.jsp`, `packages.jsp`)
| ID | Tên Test Case | Các bước thực hiện | Expected Result | Actual Result | Trạng thái |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC_SE_01 | Đăng nhập | admin / Admin123 → Đăng nhập | /packages và lời chào admin | /packages và lời chào admin | Pass |
| TC_SE_02 | Tài khoản khóa | locked / Locked123 → Đăng nhập | /login báo khóa | /login báo khóa | Pass |
| TC_SE_03 | Đăng ký và đăng nhập | Tên mới, email mới, Test123 khớp → đăng ký → đăng nhập | /login?registered=true rồi chào đúng tên | /login?registered=true rồi chào đúng tên | Pass |
| TC_SE_04 | Đăng ký sai xác nhận | Tên mới, email mới, Test123 / Test456 → đăng ký | /register báo không khớp | /register báo không khớp | Pass |
| TC_SE_05 | Thêm và đọc | staff → tạo mã mới, Mini, 120000, 3, Cat | Một dòng đúng tên, giá, suất, loại | Một dòng đúng tên, giá, suất, loại | Pass |
| TC_SE_06 | Tìm theo mã | staff → tạo Mini → tìm mã mới viết thường | Duy nhất dòng có mã vừa tạo | Duy nhất dòng có mã vừa tạo | Pass |
| TC_SE_07 | Sửa đúng ID | staff → tạo Mini → Sửa → kiểm tra ID → đổi tên thành Maxi → Lưu | Cùng ID, tên Maxi, tổng dòng không đổi | Báo trùng PK-7A7E48AC-305, vẫn là Mini · BUG-03 | Fail |
| TC_SE_08 | Xóa và tìm lại | staff → tạo Mini → Xóa theo ID → tìm lại mã | Giảm một dòng, không còn mã vừa xóa | Giảm một dòng, không còn mã vừa xóa | Pass |
