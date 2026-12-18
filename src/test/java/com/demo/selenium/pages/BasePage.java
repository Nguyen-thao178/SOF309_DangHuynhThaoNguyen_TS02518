package com.demo.selenium.pages;

import org.openqa.selenium.*;

public class BasePage {
    protected final WebDriver driver;
    protected final String url;

    BasePage(WebDriver driver, String url) {
        this.driver = driver;
        this.url = url;
    }

    protected WebElement field(String id) {
        return driver.findElement(By.id(id));
    }

    protected void fill(String id, String value) {
        field(id).clear();
        field(id).sendKeys(value);
    }

    public String text(String id) {
        return field(id).getText();
    }
}
