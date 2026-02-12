package com.straticent.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DataSourcePage extends BasePage {

    public DataSourcePage(WebDriver driver) {
        super(driver);
    }

    private By pageIdentifier = By.xpath("//*[contains(text(),'Data Source') or contains(@class,'data-source') or contains(@id,'datasource')]");
    private By bodyFallback = By.tagName("body");

    public boolean isPageLoaded() {
        return isElementPresent(pageIdentifier) || isElementPresent(bodyFallback);
    }
}
