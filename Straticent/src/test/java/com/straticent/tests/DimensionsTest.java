package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.pages.DimensionsPage;
import com.straticent.utils.BaseTest;
import com.straticent.utils.NavigationHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DimensionsTest extends BaseTest {

    @Test
    public void verifyDimensionsModule() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        new NavigationHelper(driver).navigateToDimensions();
        DimensionsPage page = new DimensionsPage(driver);
        Assert.assertTrue(page.isPageLoaded(), "Dimensions page failed to load");
    }
}
