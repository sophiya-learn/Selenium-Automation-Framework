package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.pages.ModelsPage;
import com.straticent.utils.BaseTest;
import com.straticent.utils.NavigationHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ModelsTest extends BaseTest {

    @Test
    public void verifyModelsModule() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        new NavigationHelper(driver).navigateToModels();
        ModelsPage page = new ModelsPage(driver);
        Assert.assertTrue(page.isPageLoaded(), "Models page failed to load");
    }
}
