package com.dmart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;

    // Update these locators to match the actual DMart login page DOM.
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.xpath("//button[contains(.,'Login') or contains(.,'Sign In')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isPostLoginPageLikelyVisible() {
        String currentUrl = driver.getCurrentUrl().toLowerCase();
        return currentUrl.contains("account")
                || currentUrl.contains("dashboard")
                || currentUrl.contains("my")
                || !currentUrl.equals("about:blank");
    }
}
