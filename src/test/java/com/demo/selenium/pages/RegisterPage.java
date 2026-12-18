package com.demo.selenium.pages;

import org.openqa.selenium.*;

public class RegisterPage extends BasePage {
    public RegisterPage(WebDriver driver, String url) {
        super(driver, url);
    }

    public void submit(String user, String confirm) {
        driver.get(url + "/register");
        fill("username", user);
        fill("email", user + "@example.org");
        fill("password", "Test123");
        fill("confirmPassword", confirm);
        field("btn-register").click();
    }
}
