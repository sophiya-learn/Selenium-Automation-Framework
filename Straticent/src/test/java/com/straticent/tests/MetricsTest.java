package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.pages.MetricsPage;
import com.straticent.utils.BaseTest;
import com.straticent.utils.NavigationHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MetricsTest extends BaseTest {

    @Test
    public void verifyMetricsModule() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        new NavigationHelper(driver).navigateToMetrics();
        MetricsPage page = new MetricsPage(driver);
        Assert.assertTrue(page.isPageLoaded(), "Metrics page failed to load");
    }
}
