package com.demo.selenium.pages;

import org.openqa.selenium.*;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver, String url) {
        super(driver, url);
    }

    public void submit(String user, String password) {
        driver.get(url + "/login");
        fill("username", user);
        fill("password", password);
        field("btn-login").click();
    }
}
