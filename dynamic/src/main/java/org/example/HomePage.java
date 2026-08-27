package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object representing the state of the page after a successful login.
 * (In this simple demo app, login.html just updates a message/button in place.)
 */
public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By loginButton = By.id("loginBtn");
    private final By messageText = By.id("message");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isLoginSuccessful() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(messageText)).getText();
        return text.contains("Login Successful");
    }

    public String getButtonText() {
        return driver.findElement(loginButton).getText();
    }

    public String getWelcomeMessage() {
        return driver.findElement(messageText).getText();
    }
}
