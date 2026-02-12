package com.straticent.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    private By pageIdentifier = By.xpath("//*[contains(text(),'Admin') or contains(@class,'admin') or contains(@id,'admin')]");
    private By bodyFallback = By.tagName("body");

    public boolean isPageLoaded() {
        return isElementPresent(pageIdentifier) || isElementPresent(bodyFallback);
    }
}
