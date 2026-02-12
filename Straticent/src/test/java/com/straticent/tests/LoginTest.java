package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginPageLoads() {
        LoginPage page = new LoginPage(driver);
        Assert.assertTrue(page.isPageLoaded(), "Login page failed to load");
    }

    @Test(dependsOnMethods = "verifyLoginPageLoads")
    public void verifyLoginWithValidCredentials() {
        LoginPage page = new LoginPage(driver);
        page.login();
        Assert.assertTrue(page.isLoggedIn(), "Login with valid credentials failed");
    }
}
