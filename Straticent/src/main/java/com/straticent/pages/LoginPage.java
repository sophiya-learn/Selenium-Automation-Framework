package com.straticent.pages;

import com.straticent.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPage extends BasePage {

    // Flexible selectors for email field (common patterns)
    private static final By[] EMAIL_LOCATORS = {
            By.cssSelector("input[type='email']"),
            By.id("email"),
            By.name("email"),
            By.cssSelector("input[name='username']"),
            By.xpath("//input[contains(@placeholder,'mail') or contains(@placeholder,'Email') or contains(@placeholder,'username')]"),
            By.cssSelector("input[type='text']")
    };

    // Flexible selectors for password field
    private static final By[] PASSWORD_LOCATORS = {
            By.cssSelector("input[type='password']"),
            By.id("password"),
            By.name("password"),
            By.xpath("//input[contains(@placeholder,'assword') or contains(@placeholder,'Password')]")
    };

    // Flexible selectors for login/submit button
    private static final By[] LOGIN_BUTTON_LOCATORS = {
            By.cssSelector("button[type='submit']"),
            By.xpath("//button[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'login') or contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'sign in')]"),
            By.cssSelector("input[type='submit']"),
            By.xpath("//*[contains(@class,'login') or contains(@class,'submit')]//button | //button[contains(@class,'primary')]"),
            By.xpath("//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'login')]")
    };

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return driver.getCurrentUrl().contains("thinkcove") && (findAndFillEmail() || findPasswordField() != null);
    }

    private WebElement findEmailField() {
        for (By locator : EMAIL_LOCATORS) {
            List<WebElement> elements = driver.findElements(locator);
            for (WebElement el : elements) {
                if (el.isDisplayed() && el.isEnabled()) {
                    return el;
                }
            }
        }
        return null;
    }

    private boolean findAndFillEmail() {
        WebElement emailField = findEmailField();
        if (emailField != null) {
            return true;
        }
        return false;
    }

    private WebElement findPasswordField() {
        for (By locator : PASSWORD_LOCATORS) {
            List<WebElement> elements = driver.findElements(locator);
            for (WebElement el : elements) {
                if (el.isDisplayed() && el.isEnabled()) {
                    return el;
                }
            }
        }
        return null;
    }

    private WebElement findLoginButton() {
        for (By locator : LOGIN_BUTTON_LOCATORS) {
            List<WebElement> elements = driver.findElements(locator);
            for (WebElement el : elements) {
                if (el.isDisplayed() && el.isEnabled()) {
                    return el;
                }
            }
        }
        return null;
    }

    /**
     * Performs login with credentials from config
     */
    public void login() {
        login(ConfigReader.getEmail(), ConfigReader.getPassword());
    }

    /**
     * Performs login with provided credentials
     */
    public void login(String email, String password) {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));

        WebElement emailField = findEmailField();
        if (emailField == null) {
            throw new RuntimeException("Email field not found on login page");
        }
        w.until(ExpectedConditions.visibilityOf(emailField));
        emailField.clear();
        emailField.sendKeys(email);

        WebElement pwdField = findPasswordField();
        if (pwdField == null) {
            throw new RuntimeException("Password field not found on login page");
        }
        w.until(ExpectedConditions.visibilityOf(pwdField));
        pwdField.clear();
        pwdField.sendKeys(password);

        WebElement loginBtn = findLoginButton();
        if (loginBtn == null) {
            throw new RuntimeException("Login button not found on login page");
        }
        w.until(ExpectedConditions.elementToBeClickable(loginBtn));
        loginBtn.click();
    }

    public boolean isLoggedIn() {
        // After login, URL typically changes or dashboard elements appear
        return !driver.getCurrentUrl().contains("/login") &&
                (driver.getCurrentUrl().contains("thinkcove") && driver.getPageSource().length() > 500);
    }
}
