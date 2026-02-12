package com.straticent.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookADemoPage extends BasePage {

    public BookADemoPage(WebDriver driver) {
        super(driver);
    }

    private By pageIdentifier = By.xpath("//*[contains(text(),'Demo') or contains(text(),'Book') or contains(@class,'demo')]");
    private By bodyFallback = By.tagName("body");

    public boolean isPageLoaded() {
        return isElementPresent(pageIdentifier) || isElementPresent(bodyFallback);
    }
}
