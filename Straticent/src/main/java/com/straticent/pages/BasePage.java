package com.straticent.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean isElementPresent(By locator) {
        try {
            return driver.findElements(locator).size() > 0 && driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void navigateTo(String path) {
        String baseUrl = driver.getCurrentUrl().replaceAll("/$", "").split("/")[0] + "//" +
                driver.getCurrentUrl().replaceFirst("https?://", "").split("/")[0];
        String url = path.startsWith("http") ? path : baseUrl + (path.startsWith("/") ? path : "/" + path);
        driver.get(url);
    }
}
