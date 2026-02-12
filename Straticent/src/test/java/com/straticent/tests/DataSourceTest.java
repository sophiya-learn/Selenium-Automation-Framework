package com.straticent.tests;

import com.straticent.pages.LoginPage;
import com.straticent.pages.DataSourcePage;
import com.straticent.utils.BaseTest;
import com.straticent.utils.NavigationHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DataSourceTest extends BaseTest {

    @Test
    public void verifyDataSourceModule() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        new NavigationHelper(driver).navigateToDataSource();
        DataSourcePage page = new DataSourcePage(driver);
        Assert.assertTrue(page.isPageLoaded(), "DataSource page failed to load");
    }
}
