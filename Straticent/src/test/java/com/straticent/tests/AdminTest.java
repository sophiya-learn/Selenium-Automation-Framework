package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.pages.AdminPage;
import com.straticent.utils.BaseTest;
import com.straticent.utils.NavigationHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminTest extends BaseTest {

    @Test
    public void verifyAdminModule() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        new NavigationHelper(driver).navigateToAdmin();
        AdminPage page = new AdminPage(driver);
        Assert.assertTrue(page.isPageLoaded(), "Admin page failed to load");
    }
}
