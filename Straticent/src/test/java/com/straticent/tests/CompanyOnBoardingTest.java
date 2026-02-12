package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.pages.CompanyOnBoardingPage;
import com.straticent.utils.BaseTest;
import com.straticent.utils.NavigationHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CompanyOnBoardingTest extends BaseTest {

    @Test
    public void verifyCompanyOnBoardingModule() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        new NavigationHelper(driver).navigateToCompanyOnBoarding();
        CompanyOnBoardingPage page = new CompanyOnBoardingPage(driver);
        Assert.assertTrue(page.isPageLoaded(), "CompanyOnBoarding page failed to load");
    }
}
