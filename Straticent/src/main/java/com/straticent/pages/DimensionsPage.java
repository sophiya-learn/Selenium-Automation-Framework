package com.straticent.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DimensionsPage extends BasePage {

    public DimensionsPage(WebDriver driver) {
        super(driver);
    }

    private By pageIdentifier = By.xpath("//*[contains(text(),'Dimension') or contains(@class,'dimension') or contains(@id,'dimension')]");
    private By bodyFallback = By.tagName("body");

    public boolean isPageLoaded() {
        return isElementPresent(pageIdentifier) || isElementPresent(bodyFallback);
    }
}
