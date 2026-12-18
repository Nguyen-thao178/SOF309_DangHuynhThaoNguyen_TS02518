# Bảo vệ Pet Spa Mini — Đặng Huỳnh Thảo Nguyên · TS02518

| Báo cáo / Trình bày | JUnit | TestNG | Selenium |
| :--- | :--- | :--- | :--- |
| **Testcase** | 33 ca JU_01–33 gồm 11 Auth, 9 Package, 13 SpaBill | 9 ca NG_01–09, smoke NG_01–04 | 8 ca SE_01–08 gồm 2 login, 2 register, 4 CRUD và tìm kiếm |
| **Các class đã code** | AuthServiceTest, PackageServiceTest, SpaBillServiceTest | PetSpaServletTestNG và testng.xml | BasePage, LoginPage, RegisterPage, PackagesPage, PetSpaSeleniumTest |
| **Kết quả & Report** | `mvn test -Pjunit` 32 Pass, 1 Fail. Surefire XML | `mvn test -Ptestng` 8 Pass, 1 Fail. `mvn test -Ptestng -Dgroups=smoke` 4 Pass. TestNG emailable-report.html | `mvn test -Pselenium` 7 Pass, 1 Fail. Surefire XML và 8 ảnh PNG |

Ngày 18/12/2026 đã chạy 50 ca riêng biệt, 47 Pass và 3 Fail. Smoke là tập con của TestNG. Chi tiết trong [testcase.md](testcase.md) và [BUG_REPORT.md](BUG_REPORT.md).

Mở `target/surefire-reports/` và `target/screenshots/`. Sau mỗi lượt TestNG hãy lưu riêng HTML trước khi chạy nhóm khác. Selenium tự mở và đóng Tomcat trên cổng trống. Muốn dùng server đang chạy thì thêm `"-DbaseUrl=http://localhost:8080"`.

Máy Windows này có Chrome và driver 159 trong cache. Khi Selenium Manager chờ lâu, chạy PowerShell từ thư mục dự án.

```powershell
$env:CHROME_BIN = "$HOME\.cache\selenium\chrome\win64\159.0.8154.112\chrome.exe"
mvn test -Pselenium "-Dwebdriver.chrome.driver=$HOME\.cache\selenium\chromedriver\win64\159.0.8154.112\chromedriver.exe"
```
