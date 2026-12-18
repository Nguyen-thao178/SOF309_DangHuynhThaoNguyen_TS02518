package com.demo.selenium.pages;

import org.openqa.selenium.*;

public class PackagesPage extends BasePage {
    public PackagesPage(WebDriver driver, String url) {
        super(driver, url);
    }

    public void create(String code) {
        fill("code", code);
        fill("name", "Mini");
        fill("basePrice", "120000");
        fill("dailySlots", "3");
        fill("petType", "Cat");
        field("btn-save").click();
    }

    private By row(String code) {
        return By.cssSelector("tr[data-package-code='" + code + "']");
    }

    public int total() {
        return driver.findElements(By.cssSelector("tr[data-package-code]")).size();
    }

    public int count(String code) {
        return driver.findElements(row(code)).size();
    }

    public String cell(String code, int column) {
        return driver.findElement(row(code)).findElements(By.tagName("td")).get(column - 1).getText();
    }

    public String edit(String id) {
        field("btn-edit-" + id).click();
        return field("package-id").getDomProperty("value");
    }

    public void rename(String name) {
        fill("name", name);
        field("btn-save").click();
    }

    public String feedback() {
        return driver.findElement(By.cssSelector("#success-msg, #error-msg")).getText();
    }

    public void delete(String id) {
        field("btn-delete-" + id).click();
    }

    public void search(String keyword) {
        fill("search-input", keyword);
        field("btn-search").click();
    }
}
