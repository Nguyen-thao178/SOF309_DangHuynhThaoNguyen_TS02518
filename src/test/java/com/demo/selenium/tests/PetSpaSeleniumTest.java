package com.demo.selenium.tests;

import com.demo.AppServer;
import com.demo.selenium.pages.*;
import org.apache.catalina.startup.Tomcat;
import org.junit.jupiter.api.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.*;
import java.nio.file.*;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class PetSpaSeleniumTest {
    private static Tomcat server;
    private static String url;
    private ChromeDriver driver;
    private LoginPage login;
    private RegisterPage register;
    private PackagesPage packages;
    private final String suffix = UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    private final String code = "PK-" + suffix;
    private final String user = "u" + suffix.replace("-", "");

    @BeforeAll
    static void start() throws Exception {
        url = System.getProperty("baseUrl");
        if (url == null) {
            server = AppServer.createAndStart(0);
            url = "http://localhost:" + server.getConnector().getLocalPort();
        }
    }

    @AfterAll
    static void stop() throws Exception {
        if (server != null) {
            server.stop();
            server.destroy();
        }
    }

    @BeforeEach
    void open() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1440,1400", "--disable-dev-shm-usage");
        if (System.getenv("CHROME_BIN") != null) options.setBinary(System.getenv("CHROME_BIN"));
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
        login = new LoginPage(driver, url);
        register = new RegisterPage(driver, url);
        packages = new PackagesPage(driver, url);
    }

    @AfterEach
    void capture(TestInfo info) throws Exception {
        if (driver == null) return;
        try {
            Path dir = Files.createDirectories(Path.of("target/screenshots"));
            Files.write(dir.resolve(info.getTestMethod().orElseThrow().getName() + ".png"),
                    driver.getScreenshotAs(OutputType.BYTES));
        } finally {
            driver.quit();
        }
    }

    private void create() {
        login.submit("staff", "Staff123");
        packages.create(code);
        assertEquals(1, packages.count(code));
    }

    @Test
    void TC_SE_01() {
        login.submit("admin", "Admin123");
        assertEquals(url + "/packages", driver.getCurrentUrl());
        assertTrue(packages.text("welcome-user").contains("admin"));
    }

    @Test
    void TC_SE_02() {
        login.submit("locked", "Locked123");
        assertEquals(url + "/login", driver.getCurrentUrl());
        assertTrue(login.text("error-msg").contains("khóa"));
    }

    @Test
    void TC_SE_03() {
        register.submit(user, "Test123");
        assertEquals(url + "/login?registered=true", driver.getCurrentUrl());
        login.submit(user, "Test123");
        assertTrue(packages.text("welcome-user").contains(user));
    }

    @Test
    void TC_SE_04() {
        register.submit(user, "Test456");
        assertEquals(url + "/register", driver.getCurrentUrl());
        assertTrue(register.text("error-msg").contains("không khớp"));
    }

    @Test
    void TC_SE_05() {
        create();
        assertEquals(1, packages.count(code));
        assertEquals("Mini", packages.cell(code, 3));
        assertEquals(120000, Double.parseDouble(packages.cell(code, 4)));
        assertEquals("3", packages.cell(code, 5));
        assertEquals("Cat", packages.cell(code, 6));
    }

    @Test
    void TC_SE_06() {
        create();
        packages.search(code.toLowerCase());
        assertEquals(1, packages.total());
        assertEquals(1, packages.count(code));
    }

    @Test
    void TC_SE_07() {
        create();
        String id = packages.cell(code, 1);
        int total = packages.total();
        assertEquals(id, packages.edit(id));
        packages.rename("Maxi");
        assertEquals("Maxi", packages.cell(code, 3), packages.feedback());
        assertEquals(id, packages.cell(code, 1));
        assertEquals(total, packages.total());
    }

    @Test
    void TC_SE_08() {
        create();
        int total = packages.total();
        packages.delete(packages.cell(code, 1));
        assertEquals(total - 1, packages.total());
        packages.search(code);
        assertEquals(0, packages.count(code));
    }
}
