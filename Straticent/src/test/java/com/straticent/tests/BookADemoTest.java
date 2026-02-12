package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.pages.BookADemoPage;
import com.straticent.utils.BaseTest;
import com.straticent.utils.NavigationHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookADemoTest extends BaseTest {

    @Test
    public void verifyBookADemoModule() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        new NavigationHelper(driver).navigateToBookADemo();
        BookADemoPage page = new BookADemoPage(driver);
        Assert.assertTrue(page.isPageLoaded(), "BookADemo page failed to load");
    }
}
