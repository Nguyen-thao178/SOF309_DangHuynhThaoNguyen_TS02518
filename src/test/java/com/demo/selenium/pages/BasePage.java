package com.demo.selenium.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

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

    protected void submitForm(String buttonId) {
        WebElement previous = field(buttonId);
        previous.click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.stalenessOf(previous));
    }

    protected void fill(String id, String value) {
        field(id).clear();
        field(id).sendKeys(value);
    }

    public String text(String id) {
        return field(id).getText();
    }
}
