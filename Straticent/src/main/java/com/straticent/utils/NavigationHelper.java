package com.straticent.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Helper for navigating to module pages. Uses flexible selectors for sidebar/menu links.
 */
public class NavigationHelper {
    private final WebDriver driver;
    private static final String BASE = ConfigReader.getBaseUrl();

    public NavigationHelper(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToModels() {
        navigateToPath("/models", "Models", "model");
    }

    public void navigateToMetrics() {
        navigateToPath("/metrics", "Metrics", "metric");
    }

    public void navigateToAdmin() {
        navigateToPath("/admin", "Admin", "admin");
    }

    public void navigateToDataSource() {
        navigateToPath("/data-source", "Data Source", "data.source");
    }

    public void navigateToChartOfAccounts() {
        navigateToPath("/chart-of-accounts", "Chart of Accounts", "chart");
    }

    public void navigateToDimensions() {
        navigateToPath("/dimensions", "Dimensions", "dimension");
    }

    public void navigateToCompanyOnBoarding() {
        navigateToPath("/company-onboarding", "Company Onboarding", "company");
    }

    public void navigateToBookADemo() {
        navigateToPath("/book-demo", "Book a Demo", "demo");
    }

    private void navigateToPath(String path, String linkText, String partialLink) {
        String url = BASE.replaceAll("/$", "") + path;
        driver.get(url);

        // If redirected to login, try clicking sidebar/menu link by text
        if (driver.getCurrentUrl().contains("/login") || !driver.getCurrentUrl().contains(path.replace("/", ""))) {
            clickMenuLink(linkText, partialLink);
        }
    }

    private void clickMenuLink(String linkText, String partialText) {
        By[] locators = {
                By.linkText(linkText),
                By.partialLinkText(linkText),
                By.partialLinkText(partialText),
                By.xpath("//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + partialText.toLowerCase() + "')]"),
                By.xpath("//*[contains(@class,'nav') or contains(@class,'menu')]//a[contains(text(),'" + linkText + "')]"),
                By.xpath("//span[contains(text(),'" + linkText + "')]/.."),
                By.xpath("//*[contains(text(),'" + linkText + "')]")
        };
        for (By loc : locators) {
            List<WebElement> els = driver.findElements(loc);
            for (WebElement el : els) {
                if (el.isDisplayed() && el.isEnabled()) {
                    el.click();
                    return;
                }
            }
        }
    }
}
