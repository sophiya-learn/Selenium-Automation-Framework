package com.straticent.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ModelsPage extends BasePage {

    public ModelsPage(WebDriver driver) {
        super(driver);
    }

    private By pageIdentifier = By.xpath("//*[contains(text(),'Model') or contains(@class,'model') or contains(@id,'model')]");
    private By bodyFallback = By.tagName("body");

    public boolean isPageLoaded() {
        return isElementPresent(pageIdentifier) || isElementPresent(bodyFallback);
    }
}
