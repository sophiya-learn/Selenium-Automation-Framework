package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.pages.ChartOfAccountsPage;
import com.straticent.utils.BaseTest;
import com.straticent.utils.NavigationHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ChartOfAccountsTest extends BaseTest {

    @Test
    public void verifyChartOfAccountsModule() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        new NavigationHelper(driver).navigateToChartOfAccounts();
        ChartOfAccountsPage page = new ChartOfAccountsPage(driver);
        Assert.assertTrue(page.isPageLoaded(), "ChartOfAccounts page failed to load");
    }
}
